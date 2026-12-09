package defpackage;
public abstract class gm9 {
    public final float a;
    public final float b;

    public gm9(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(gm9 gm9Var, gm9 gm9Var2) {
        return n2f.a(gm9Var.a, gm9Var.b, gm9Var2.a, gm9Var2.b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof gm9) {
            gm9 gm9Var = (gm9) obj;
            if (this.a == gm9Var.a && this.b == gm9Var.b) {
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
