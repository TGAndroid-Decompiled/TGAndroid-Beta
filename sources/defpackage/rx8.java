package defpackage;
public final class rx8 {
    public final double a;
    public final double b;
    public final double c;
    public boolean d;

    public rx8(double d, double d2, double d3, int i) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = true;
    }

    public final float a(rx8 rx8Var) {
        return (float) Math.sqrt(Math.pow(this.c - rx8Var.c, 2.0d) + Math.pow(this.b - rx8Var.b, 2.0d) + Math.pow(this.a - rx8Var.a, 2.0d));
    }

    public final rx8 b(rx8 rx8Var) {
        return new rx8((this.a + rx8Var.a) * 0.5d, (this.b + rx8Var.b) * 0.5d, (this.c + rx8Var.c) * 0.5d);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof rx8)) {
            return false;
        }
        rx8 rx8Var = (rx8) obj;
        if (this.a != rx8Var.a || this.b != rx8Var.b || this.c != rx8Var.c) {
            return false;
        }
        return true;
    }

    public rx8(double d, double d2, double d3) {
        this.a = d;
        this.b = d2;
        this.c = d3;
    }
}
