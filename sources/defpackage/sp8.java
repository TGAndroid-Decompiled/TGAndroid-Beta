package defpackage;
public final class sp8 {
    public final double a;
    public final double b;
    public final double c;
    public boolean d;

    public sp8(double d, double d2, double d3, int i) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = true;
    }

    public final float a(sp8 sp8Var) {
        return (float) Math.sqrt(Math.pow(this.c - sp8Var.c, 2.0d) + Math.pow(this.b - sp8Var.b, 2.0d) + Math.pow(this.a - sp8Var.a, 2.0d));
    }

    public final sp8 b(sp8 sp8Var) {
        return new sp8((this.a + sp8Var.a) * 0.5d, (this.b + sp8Var.b) * 0.5d, (this.c + sp8Var.c) * 0.5d);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof sp8)) {
            return false;
        }
        sp8 sp8Var = (sp8) obj;
        if (this.a != sp8Var.a || this.b != sp8Var.b || this.c != sp8Var.c) {
            return false;
        }
        return true;
    }

    public sp8(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }
}
