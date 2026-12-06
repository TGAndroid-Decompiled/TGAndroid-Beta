package defpackage;
public final class sx4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final ti2 e;

    public sx4(String str, String str2, String str3, String str4, ti2 ti2Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = ti2Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sx4) {
            sx4 sx4Var = (sx4) obj;
            if (this.a.equals(sx4Var.a) && this.b.equals(sx4Var.b) && this.c.equals(sx4Var.c) && this.d.equals(sx4Var.d) && this.e == sx4Var.e) {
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
