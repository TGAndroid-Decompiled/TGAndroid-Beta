package defpackage;
public final class ll8 {
    public final double a;
    public final double b;
    public final double c;
    public boolean d;

    public ll8(double d, double d2, double d3, int i) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = true;
    }

    public final float a(ll8 ll8Var) {
        return (float) Math.sqrt(Math.pow(this.c - ll8Var.c, 2.0d) + Math.pow(this.b - ll8Var.b, 2.0d) + Math.pow(this.a - ll8Var.a, 2.0d));
    }

    public final ll8 b(ll8 ll8Var) {
        return new ll8((this.a + ll8Var.a) * 0.5d, (this.b + ll8Var.b) * 0.5d, (this.c + ll8Var.c) * 0.5d);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ll8)) {
            return false;
        }
        ll8 ll8Var = (ll8) obj;
        if (this.a != ll8Var.a || this.b != ll8Var.b || this.c != ll8Var.c) {
            return false;
        }
        return true;
    }

    public ll8(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }
}
