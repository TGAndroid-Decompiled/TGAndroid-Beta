package defpackage;
public final class ll2 {
    public final String a;
    public final String b;

    public ll2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ll2) {
            ll2 ll2Var = (ll2) obj;
            if (this.a.equals(ll2Var.a) && this.b.equals(ll2Var.b)) {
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
