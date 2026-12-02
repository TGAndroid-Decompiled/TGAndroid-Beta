package defpackage;
public final class bm8 {
    public final double a;
    public final double b;
    public final double c;
    public boolean d;

    public bm8(double d, double d2, double d3, int i) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = true;
    }

    public final float a(bm8 bm8Var) {
        return (float) Math.sqrt(Math.pow(this.c - bm8Var.c, 2.0d) + Math.pow(this.b - bm8Var.b, 2.0d) + Math.pow(this.a - bm8Var.a, 2.0d));
    }

    public final bm8 b(bm8 bm8Var) {
        return new bm8((this.a + bm8Var.a) * 0.5d, (this.b + bm8Var.b) * 0.5d, (this.c + bm8Var.c) * 0.5d);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bm8)) {
            return false;
        }
        bm8 bm8Var = (bm8) obj;
        if (this.a != bm8Var.a || this.b != bm8Var.b || this.c != bm8Var.c) {
            return false;
        }
        return true;
    }

    public bm8(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }
}
