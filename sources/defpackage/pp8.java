package defpackage;
public final class pp8 {
    public final double a;
    public final double b;
    public final double c;
    public boolean d;

    public pp8(double d, double d2, double d3, int i) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = true;
    }

    public final float a(pp8 pp8Var) {
        return (float) Math.sqrt(Math.pow(this.c - pp8Var.c, 2.0d) + Math.pow(this.b - pp8Var.b, 2.0d) + Math.pow(this.a - pp8Var.a, 2.0d));
    }

    public final pp8 b(pp8 pp8Var) {
        return new pp8((this.a + pp8Var.a) * 0.5d, (this.b + pp8Var.b) * 0.5d, (this.c + pp8Var.c) * 0.5d);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof pp8)) {
            return false;
        }
        pp8 pp8Var = (pp8) obj;
        if (this.a != pp8Var.a || this.b != pp8Var.b || this.c != pp8Var.c) {
            return false;
        }
        return true;
    }

    public pp8(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }
}
