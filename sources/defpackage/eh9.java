package defpackage;
public abstract class eh9 {
    public final float a;
    public final float b;

    public eh9(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(eh9 eh9Var, eh9 eh9Var2) {
        return nwe.a(eh9Var.a, eh9Var.b, eh9Var2.a, eh9Var2.b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof eh9) {
            eh9 eh9Var = (eh9) obj;
            if (this.a == eh9Var.a && this.b == eh9Var.b) {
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
