package defpackage;
public final class ul2 {
    public final String a;
    public final String b;

    public ul2(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ul2) {
            ul2 ul2Var = (ul2) obj;
            if (this.a.equals(ul2Var.a) && this.b.equals(ul2Var.b)) {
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
