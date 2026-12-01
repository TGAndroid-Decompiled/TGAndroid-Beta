package defpackage;
public final class kl8 {
    public final double a;
    public final double b;
    public final double c;
    public boolean d;

    public kl8(double d, double d2, double d3, int i) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = true;
    }

    public final float a(kl8 kl8Var) {
        return (float) Math.sqrt(Math.pow(this.c - kl8Var.c, 2.0d) + Math.pow(this.b - kl8Var.b, 2.0d) + Math.pow(this.a - kl8Var.a, 2.0d));
    }

    public final kl8 b(kl8 kl8Var) {
        return new kl8((this.a + kl8Var.a) * 0.5d, (this.b + kl8Var.b) * 0.5d, (this.c + kl8Var.c) * 0.5d);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kl8)) {
            return false;
        }
        kl8 kl8Var = (kl8) obj;
        if (this.a != kl8Var.a || this.b != kl8Var.b || this.c != kl8Var.c) {
            return false;
        }
        return true;
    }

    public kl8(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }
}
