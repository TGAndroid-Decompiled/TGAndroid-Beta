package defpackage;
public final class mp8 {
    public final double a;
    public final double b;
    public final double c;
    public boolean d;

    public mp8(double d, double d2, double d3, int i) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = true;
    }

    public final float a(mp8 mp8Var) {
        return (float) Math.sqrt(Math.pow(this.c - mp8Var.c, 2.0d) + Math.pow(this.b - mp8Var.b, 2.0d) + Math.pow(this.a - mp8Var.a, 2.0d));
    }

    public final mp8 b(mp8 mp8Var) {
        return new mp8((this.a + mp8Var.a) * 0.5d, (this.b + mp8Var.b) * 0.5d, (this.c + mp8Var.c) * 0.5d);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof mp8)) {
            return false;
        }
        mp8 mp8Var = (mp8) obj;
        if (this.a != mp8Var.a || this.b != mp8Var.b || this.c != mp8Var.c) {
            return false;
        }
        return true;
    }

    public mp8(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }
}
