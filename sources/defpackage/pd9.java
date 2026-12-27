package defpackage;
public final class pd9 {
    public final int a;
    public final boolean b;

    public pd9(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && pd9.class == obj.getClass()) {
                pd9 pd9Var = (pd9) obj;
                if (this.a == pd9Var.a && this.b == pd9Var.b) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (this.a * 31) + (this.b ? 1 : 0);
    }
}
