package defpackage;
public final class ux4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final xi2 e;

    public ux4(String str, String str2, String str3, String str4, xi2 xi2Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = xi2Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ux4) {
            ux4 ux4Var = (ux4) obj;
            if (this.a.equals(ux4Var.a) && this.b.equals(ux4Var.b) && this.c.equals(ux4Var.c) && this.d.equals(ux4Var.d) && this.e == ux4Var.e) {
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
