package defpackage;
public final class fk8 {
    public final double a;
    public final double b;
    public final double c;
    public boolean d;

    public fk8(double d, double d2, double d3, int i) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = true;
    }

    public final float a(fk8 fk8Var) {
        return (float) Math.sqrt(Math.pow(this.c - fk8Var.c, 2.0d) + Math.pow(this.b - fk8Var.b, 2.0d) + Math.pow(this.a - fk8Var.a, 2.0d));
    }

    public final fk8 b(fk8 fk8Var) {
        return new fk8((this.a + fk8Var.a) * 0.5d, (this.b + fk8Var.b) * 0.5d, (this.c + fk8Var.c) * 0.5d);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fk8)) {
            return false;
        }
        fk8 fk8Var = (fk8) obj;
        if (this.a != fk8Var.a || this.b != fk8Var.b || this.c != fk8Var.c) {
            return false;
        }
        return true;
    }

    public fk8(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }
}
