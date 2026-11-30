package defpackage;
public abstract class ug9 {
    public final float a;
    public final float b;

    public ug9(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(ug9 ug9Var, ug9 ug9Var2) {
        return awe.a(ug9Var.a, ug9Var.b, ug9Var2.a, ug9Var2.b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ug9) {
            ug9 ug9Var = (ug9) obj;
            if (this.a == ug9Var.a && this.b == ug9Var.b) {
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
