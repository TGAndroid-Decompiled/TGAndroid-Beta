package defpackage;
public final class lk2 {
    public final String a;
    public final String b;

    public lk2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lk2) {
            lk2 lk2Var = (lk2) obj;
            if (this.a.equals(lk2Var.a) && this.b.equals(lk2Var.b)) {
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
