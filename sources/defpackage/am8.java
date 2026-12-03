package defpackage;
public final class am8 {
    public final double a;
    public final double b;
    public final double c;
    public boolean d;

    public am8(double d, double d2, double d3, int i) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = true;
    }

    public final float a(am8 am8Var) {
        return (float) Math.sqrt(Math.pow(this.c - am8Var.c, 2.0d) + Math.pow(this.b - am8Var.b, 2.0d) + Math.pow(this.a - am8Var.a, 2.0d));
    }

    public final am8 b(am8 am8Var) {
        return new am8((this.a + am8Var.a) * 0.5d, (this.b + am8Var.b) * 0.5d, (this.c + am8Var.c) * 0.5d);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof am8)) {
            return false;
        }
        am8 am8Var = (am8) obj;
        if (this.a != am8Var.a || this.b != am8Var.b || this.c != am8Var.c) {
            return false;
        }
        return true;
    }

    public am8(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }
}
