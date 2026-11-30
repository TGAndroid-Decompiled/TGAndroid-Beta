package defpackage;
public abstract class bi9 {
    public final float a;
    public final float b;

    public bi9(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(bi9 bi9Var, bi9 bi9Var2) {
        return vxe.a(bi9Var.a, bi9Var.b, bi9Var2.a, bi9Var2.b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bi9) {
            bi9 bi9Var = (bi9) obj;
            if (this.a == bi9Var.a && this.b == bi9Var.b) {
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
