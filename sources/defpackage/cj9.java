package defpackage;
public abstract class cj9 {
    public final float a;
    public final float b;

    public cj9(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(cj9 cj9Var, cj9 cj9Var2) {
        return wye.a(cj9Var.a, cj9Var.b, cj9Var2.a, cj9Var2.b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cj9) {
            cj9 cj9Var = (cj9) obj;
            if (this.a == cj9Var.a && this.b == cj9Var.b) {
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
