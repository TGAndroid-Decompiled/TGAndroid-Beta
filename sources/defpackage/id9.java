package defpackage;
public final class id9 {
    public static final id9 c = new id9(0, false);
    public final byte a;
    public final boolean b;

    public id9(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && id9.class == obj.getClass()) {
                id9 id9Var = (id9) obj;
                if (this.a == id9Var.a && this.b == id9Var.b) {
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
