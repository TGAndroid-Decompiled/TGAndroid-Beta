package defpackage;
public final class pn8 {
    public final double a;
    public final double b;
    public final double c;
    public boolean d;

    public pn8(double d, double d2, double d3, int i) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = true;
    }

    public final float a(pn8 pn8Var) {
        return (float) Math.sqrt(Math.pow(this.c - pn8Var.c, 2.0d) + Math.pow(this.b - pn8Var.b, 2.0d) + Math.pow(this.a - pn8Var.a, 2.0d));
    }

    public final pn8 b(pn8 pn8Var) {
        return new pn8((this.a + pn8Var.a) * 0.5d, (this.b + pn8Var.b) * 0.5d, (this.c + pn8Var.c) * 0.5d);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pn8)) {
            return false;
        }
        pn8 pn8Var = (pn8) obj;
        if (this.a != pn8Var.a || this.b != pn8Var.b || this.c != pn8Var.c) {
            return false;
        }
        return true;
    }

    public pn8(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }
}
