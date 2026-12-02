package defpackage;
public final class ag9 {
    public static final ag9 c = new ag9(0, false);
    public final byte a;
    public final boolean b;

    public ag9(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ag9.class == obj.getClass()) {
                ag9 ag9Var = (ag9) obj;
                if (this.a == ag9Var.a && this.b == ag9Var.b) {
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
