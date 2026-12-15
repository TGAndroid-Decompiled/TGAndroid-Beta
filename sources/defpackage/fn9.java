package defpackage;
public abstract class fn9 {
    public final float a;
    public final float b;

    public fn9(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(fn9 fn9Var, fn9 fn9Var2) {
        return l4f.a(fn9Var.a, fn9Var.b, fn9Var2.a, fn9Var2.b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fn9) {
            fn9 fn9Var = (fn9) obj;
            if (this.a == fn9Var.a && this.b == fn9Var.b) {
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
