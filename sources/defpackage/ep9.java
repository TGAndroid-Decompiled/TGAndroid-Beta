package defpackage;
public abstract class ep9 {
    public final float a;
    public final float b;

    public ep9(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(ep9 ep9Var, ep9 ep9Var2) {
        return t7f.a(ep9Var.a, ep9Var.b, ep9Var2.a, ep9Var2.b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ep9) {
            ep9 ep9Var = (ep9) obj;
            if (this.a == ep9Var.a && this.b == ep9Var.b) {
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
