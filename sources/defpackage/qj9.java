package defpackage;
public final class qj9 {
    public static final qj9 c = new qj9(0, false);
    public final byte a;
    public final boolean b;

    public qj9(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && qj9.class == obj.getClass()) {
                qj9 qj9Var = (qj9) obj;
                if (this.a == qj9Var.a && this.b == qj9Var.b) {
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
