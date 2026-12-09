package defpackage;
public final class dm2 {
    public final String a;
    public final String b;

    public dm2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dm2) {
            dm2 dm2Var = (dm2) obj;
            if (this.a.equals(dm2Var.a) && this.b.equals(dm2Var.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }
}
