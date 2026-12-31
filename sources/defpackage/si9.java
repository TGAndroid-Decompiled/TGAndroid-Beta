package defpackage;
public abstract class si9 {
    public final float a;
    public final float b;

    public si9(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(si9 si9Var, si9 si9Var2) {
        return n3i.a(si9Var.a, si9Var.b, si9Var2.a, si9Var2.b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof si9) {
            si9 si9Var = (si9) obj;
            if (this.a == si9Var.a && this.b == si9Var.b) {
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
