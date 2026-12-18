package defpackage;
public final class jw8 {
    public final double a;
    public final double b;
    public final double c;
    public boolean d;

    public jw8(double d, double d2, double d3, int i) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = true;
    }

    public final float a(jw8 jw8Var) {
        return (float) Math.sqrt(Math.pow(this.c - jw8Var.c, 2.0d) + Math.pow(this.b - jw8Var.b, 2.0d) + Math.pow(this.a - jw8Var.a, 2.0d));
    }

    public final jw8 b(jw8 jw8Var) {
        return new jw8((this.a + jw8Var.a) * 0.5d, (this.b + jw8Var.b) * 0.5d, (this.c + jw8Var.c) * 0.5d);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof jw8)) {
            return false;
        }
        jw8 jw8Var = (jw8) obj;
        if (this.a != jw8Var.a || this.b != jw8Var.b || this.c != jw8Var.c) {
            return false;
        }
        return true;
    }

    public jw8(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }
}
