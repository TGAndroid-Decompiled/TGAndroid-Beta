package defpackage;
public final class a49 {
    public final String a;
    public final String b;
    public final int c;

    public a49(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.hashCode() + (str.hashCode() * 31);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a49) {
            a49 a49Var = (a49) obj;
            if (this.a.equals(a49Var.a) && this.b.equals(a49Var.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.c;
    }
}
