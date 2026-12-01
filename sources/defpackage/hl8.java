package defpackage;
public final class hl8 {
    public final double a;
    public final double b;
    public final double c;
    public boolean d;

    public hl8(double d, double d2, double d3, int i) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = true;
    }

    public final float a(hl8 hl8Var) {
        return (float) Math.sqrt(Math.pow(this.c - hl8Var.c, 2.0d) + Math.pow(this.b - hl8Var.b, 2.0d) + Math.pow(this.a - hl8Var.a, 2.0d));
    }

    public final hl8 b(hl8 hl8Var) {
        return new hl8((this.a + hl8Var.a) * 0.5d, (this.b + hl8Var.b) * 0.5d, (this.c + hl8Var.c) * 0.5d);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof hl8)) {
            return false;
        }
        hl8 hl8Var = (hl8) obj;
        if (this.a != hl8Var.a || this.b != hl8Var.b || this.c != hl8Var.c) {
            return false;
        }
        return true;
    }

    public hl8(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }
}
