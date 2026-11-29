package defpackage;
public final class hj8 {
    public final double a;
    public final double b;
    public final double c;
    public boolean d;

    public hj8(double d, double d2, double d3, int i) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = true;
    }

    public final float a(hj8 hj8Var) {
        return (float) Math.sqrt(Math.pow(this.c - hj8Var.c, 2.0d) + Math.pow(this.b - hj8Var.b, 2.0d) + Math.pow(this.a - hj8Var.a, 2.0d));
    }

    public final hj8 b(hj8 hj8Var) {
        return new hj8((this.a + hj8Var.a) * 0.5d, (this.b + hj8Var.b) * 0.5d, (this.c + hj8Var.c) * 0.5d);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hj8)) {
            return false;
        }
        hj8 hj8Var = (hj8) obj;
        if (this.a != hj8Var.a || this.b != hj8Var.b || this.c != hj8Var.c) {
            return false;
        }
        return true;
    }

    public hj8(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }
}
