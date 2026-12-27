package defpackage;
public abstract class sv9 {
    public final float a;
    public final float b;

    public sv9(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(sv9 sv9Var, sv9 sv9Var2) {
        return w0h.a(sv9Var.a, sv9Var.b, sv9Var2.a, sv9Var2.b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sv9) {
            sv9 sv9Var = (sv9) obj;
            if (this.a == sv9Var.a && this.b == sv9Var.b) {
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
