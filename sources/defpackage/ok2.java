package defpackage;
public final class ok2 {
    public final String a;
    public final String b;

    public ok2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ok2) {
            ok2 ok2Var = (ok2) obj;
            if (this.a.equals(ok2Var.a) && this.b.equals(ok2Var.b)) {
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
