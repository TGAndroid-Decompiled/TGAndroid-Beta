package defpackage;
public final class so2 {
    public final String a;
    public final String b;

    public so2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof so2) {
            so2 so2Var = (so2) obj;
            if (this.a.equals(so2Var.a) && this.b.equals(so2Var.b)) {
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
