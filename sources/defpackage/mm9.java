package defpackage;
public abstract class mm9 {
    public final float a;
    public final float b;

    public mm9(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(mm9 mm9Var, mm9 mm9Var2) {
        return srh.a(mm9Var.a, mm9Var.b, mm9Var2.a, mm9Var2.b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof mm9) {
            mm9 mm9Var = (mm9) obj;
            if (this.a == mm9Var.a && this.b == mm9Var.b) {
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
