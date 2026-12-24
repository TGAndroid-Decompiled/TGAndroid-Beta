package defpackage;
public final class om2 {
    public final String a;
    public final String b;

    public om2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof om2) {
            om2 om2Var = (om2) obj;
            if (this.a.equals(om2Var.a) && this.b.equals(om2Var.b)) {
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
