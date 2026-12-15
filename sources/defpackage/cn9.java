package defpackage;
public abstract class cn9 {
    public final float a;
    public final float b;

    public cn9(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(cn9 cn9Var, cn9 cn9Var2) {
        return b4f.a(cn9Var.a, cn9Var.b, cn9Var2.a, cn9Var2.b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cn9) {
            cn9 cn9Var = (cn9) obj;
            if (this.a == cn9Var.a && this.b == cn9Var.b) {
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
