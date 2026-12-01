package defpackage;
public final class jf9 {
    public static final jf9 c = new jf9(0, false);
    public final byte a;
    public final boolean b;

    public jf9(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && jf9.class == obj.getClass()) {
                jf9 jf9Var = (jf9) obj;
                if (this.a == jf9Var.a && this.b == jf9Var.b) {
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
