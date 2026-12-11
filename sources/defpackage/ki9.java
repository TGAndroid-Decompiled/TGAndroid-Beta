package defpackage;
public final class ki9 {
    public static final ki9 c = new ki9(0, false);
    public final byte a;
    public final boolean b;

    public ki9(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && ki9.class == obj.getClass()) {
                ki9 ki9Var = (ki9) obj;
                if (this.a == ki9Var.a && this.b == ki9Var.b) {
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
