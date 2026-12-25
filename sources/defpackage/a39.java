package defpackage;
public final class a39 {
    public final String a;
    public final String b;
    public final int c;

    public a39(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.hashCode() + (str.hashCode() * 31);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a39) {
            a39 a39Var = (a39) obj;
            if (this.a.equals(a39Var.a) && this.b.equals(a39Var.b)) {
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
