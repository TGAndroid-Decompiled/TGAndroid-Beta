package defpackage;
public final class mo8 {
    public final double a;
    public final double b;
    public final double c;
    public boolean d;

    public mo8(double d, double d2, double d3, int i) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = true;
    }

    public final float a(mo8 mo8Var) {
        return (float) Math.sqrt(Math.pow(this.c - mo8Var.c, 2.0d) + Math.pow(this.b - mo8Var.b, 2.0d) + Math.pow(this.a - mo8Var.a, 2.0d));
    }

    public final mo8 b(mo8 mo8Var) {
        return new mo8((this.a + mo8Var.a) * 0.5d, (this.b + mo8Var.b) * 0.5d, (this.c + mo8Var.c) * 0.5d);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mo8)) {
            return false;
        }
        mo8 mo8Var = (mo8) obj;
        if (this.a != mo8Var.a || this.b != mo8Var.b || this.c != mo8Var.c) {
            return false;
        }
        return true;
    }

    public mo8(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }
}
