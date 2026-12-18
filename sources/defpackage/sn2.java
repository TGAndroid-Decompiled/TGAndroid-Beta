package defpackage;
public final class sn2 {
    public final String a;
    public final String b;

    public sn2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sn2) {
            sn2 sn2Var = (sn2) obj;
            if (this.a.equals(sn2Var.a) && this.b.equals(sn2Var.b)) {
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
