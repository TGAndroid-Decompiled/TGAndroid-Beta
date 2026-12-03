package defpackage;
public final class cx4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final oi2 e;

    public cx4(String str, String str2, String str3, String str4, oi2 oi2Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = oi2Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cx4) {
            cx4 cx4Var = (cx4) obj;
            if (this.a.equals(cx4Var.a) && this.b.equals(cx4Var.b) && this.c.equals(cx4Var.c) && this.d.equals(cx4Var.d) && this.e == cx4Var.e) {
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
