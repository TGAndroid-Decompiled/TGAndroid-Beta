package defpackage;
public final class kf9 {
    public static final kf9 c = new kf9(0, false);
    public final byte a;
    public final boolean b;

    public kf9(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && kf9.class == obj.getClass()) {
                kf9 kf9Var = (kf9) obj;
                if (this.a == kf9Var.a && this.b == kf9Var.b) {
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
