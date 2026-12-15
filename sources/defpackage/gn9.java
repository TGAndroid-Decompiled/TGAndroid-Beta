package defpackage;
public abstract class gn9 {
    public final float a;
    public final float b;

    public gn9(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(gn9 gn9Var, gn9 gn9Var2) {
        return n4f.a(gn9Var.a, gn9Var.b, gn9Var2.a, gn9Var2.b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gn9) {
            gn9 gn9Var = (gn9) obj;
            if (this.a == gn9Var.a && this.b == gn9Var.b) {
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
