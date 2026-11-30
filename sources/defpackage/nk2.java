package defpackage;
public final class nk2 {
    public final String a;
    public final String b;

    public nk2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof nk2) {
            nk2 nk2Var = (nk2) obj;
            if (this.a.equals(nk2Var.a) && this.b.equals(nk2Var.b)) {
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
