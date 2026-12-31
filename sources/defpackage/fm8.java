package defpackage;
public final class fm8 {
    public final double a;
    public final double b;
    public final double c;
    public boolean d;

    public fm8(double d, double d2, double d3, int i) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = true;
    }

    public final float a(fm8 fm8Var) {
        return (float) Math.sqrt(Math.pow(this.c - fm8Var.c, 2.0d) + Math.pow(this.b - fm8Var.b, 2.0d) + Math.pow(this.a - fm8Var.a, 2.0d));
    }

    public final fm8 b(fm8 fm8Var) {
        return new fm8((this.a + fm8Var.a) * 0.5d, (this.b + fm8Var.b) * 0.5d, (this.c + fm8Var.c) * 0.5d);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fm8)) {
            return false;
        }
        fm8 fm8Var = (fm8) obj;
        if (this.a != fm8Var.a || this.b != fm8Var.b || this.c != fm8Var.c) {
            return false;
        }
        return true;
    }

    public fm8(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }
}
