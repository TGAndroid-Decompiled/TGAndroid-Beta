package defpackage;
public abstract class fj9 {
    public final float a;
    public final float b;

    public fj9(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(fj9 fj9Var, fj9 fj9Var2) {
        return aze.a(fj9Var.a, fj9Var.b, fj9Var2.a, fj9Var2.b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fj9) {
            fj9 fj9Var = (fj9) obj;
            if (this.a == fj9Var.a && this.b == fj9Var.b) {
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
