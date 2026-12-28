package defpackage;
public final class vi9 {
    public static final vi9 c = new vi9(0, false);
    public final byte a;
    public final boolean b;

    public vi9(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && vi9.class == obj.getClass()) {
                vi9 vi9Var = (vi9) obj;
                if (this.a == vi9Var.a && this.b == vi9Var.b) {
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
