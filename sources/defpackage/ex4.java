package defpackage;
public final class ex4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final pi2 e;

    public ex4(String str, String str2, String str3, String str4, pi2 pi2Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = pi2Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ex4) {
            ex4 ex4Var = (ex4) obj;
            if (this.a.equals(ex4Var.a) && this.b.equals(ex4Var.b) && this.c.equals(ex4Var.c) && this.d.equals(ex4Var.d) && this.e == ex4Var.e) {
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
