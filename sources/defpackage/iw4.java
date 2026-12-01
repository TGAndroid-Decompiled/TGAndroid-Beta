package defpackage;
public final class iw4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final bi2 e;

    public iw4(String str, String str2, String str3, String str4, bi2 bi2Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = bi2Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof iw4) {
            iw4 iw4Var = (iw4) obj;
            if (this.a.equals(iw4Var.a) && this.b.equals(iw4Var.b) && this.c.equals(iw4Var.c) && this.d.equals(iw4Var.d) && this.e == iw4Var.e) {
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
