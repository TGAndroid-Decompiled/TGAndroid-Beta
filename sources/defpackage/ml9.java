package defpackage;
public abstract class ml9 {
    public final float a;
    public final float b;

    public ml9(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(ml9 ml9Var, ml9 ml9Var2) {
        return s1f.a(ml9Var.a, ml9Var.b, ml9Var2.a, ml9Var2.b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ml9) {
            ml9 ml9Var = (ml9) obj;
            if (this.a == ml9Var.a && this.b == ml9Var.b) {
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
