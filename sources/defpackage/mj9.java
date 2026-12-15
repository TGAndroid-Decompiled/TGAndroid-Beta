package defpackage;
public final class mj9 {
    public static final mj9 c = new mj9(0, false);
    public final byte a;
    public final boolean b;

    public mj9(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && mj9.class == obj.getClass()) {
                mj9 mj9Var = (mj9) obj;
                if (this.a == mj9Var.a && this.b == mj9Var.b) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (this.a << 1) + (this.b ? 1 : 0);
    }
}
