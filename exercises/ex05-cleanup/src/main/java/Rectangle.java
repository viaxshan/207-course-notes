/**
 * Rectangle class.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Constructs a Rectangle object.
   *
   * @param w a double indicating the width of the rectangle
   * @param h a double indicating the height of the rectangle
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Returns the area of the rectangle.
   *
   * @return the area of the rectangle
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle.
   *
   * @param factor a double indicating the factor to scale the rectangle by.
   */
  public void scale(double factor) {
    width *= factor;
    height *= factor;
  }

  /**
   * Compares the Rectangle object to another provided Rectangle object.
   *
   * @param other a Rectangle object to be compared to
   * @return whether this Rectangle object is larger than the provided Rectangle object
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}
