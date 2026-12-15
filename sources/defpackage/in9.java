package defpackage;
public abstract class in9 {
    public final float a;
    public final float b;

    public in9(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static float a(in9 in9Var, in9 in9Var2) {
        return p4f.a(in9Var.a, in9Var.b, in9Var2.a, in9Var2.b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof in9) {
            in9 in9Var = (in9) obj;
            if (this.a == in9Var.a && this.b == in9Var.b) {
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
