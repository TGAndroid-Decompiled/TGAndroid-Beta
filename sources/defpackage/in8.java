package defpackage;
public final class in8 {
    public final double a;
    public final double b;
    public final double c;
    public boolean d;

    public in8(double d, double d2, double d3, int i) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = true;
    }

    public final float a(in8 in8Var) {
        return (float) Math.sqrt(Math.pow(this.c - in8Var.c, 2.0d) + Math.pow(this.b - in8Var.b, 2.0d) + Math.pow(this.a - in8Var.a, 2.0d));
    }

    public final in8 b(in8 in8Var) {
        return new in8((this.a + in8Var.a) * 0.5d, (this.b + in8Var.b) * 0.5d, (this.c + in8Var.c) * 0.5d);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof in8)) {
            return false;
        }
        in8 in8Var = (in8) obj;
        if (this.a != in8Var.a || this.b != in8Var.b || this.c != in8Var.c) {
            return false;
        }
        return true;
    }

    public in8(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }
}
