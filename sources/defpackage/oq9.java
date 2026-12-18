package defpackage;
public final class oq9 {
    public static final oq9 c = new oq9(0, false);
    public final byte a;
    public final boolean b;

    public oq9(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && oq9.class == obj.getClass()) {
                oq9 oq9Var = (oq9) obj;
                if (this.a == oq9Var.a && this.b == oq9Var.b) {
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
