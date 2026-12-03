package defpackage;
public abstract class uj9 {
    public final float a;
    public final float b;

    public uj9(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(uj9 uj9Var, uj9 uj9Var2) {
        return xze.a(uj9Var.a, uj9Var.b, uj9Var2.a, uj9Var2.b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof uj9) {
            uj9 uj9Var = (uj9) obj;
            if (this.a == uj9Var.a && this.b == uj9Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.b) + (Float.floatToIntBits(this.a) * 31);
    }

    public final String toString() {
        return "(" + this.a + ',' + this.b + ')';
    }
}
