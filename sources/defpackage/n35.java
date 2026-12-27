package defpackage;
public final class n35 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final gl2 e;

    public n35(String str, String str2, String str3, String str4, gl2 gl2Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = gl2Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n35) {
            n35 n35Var = (n35) obj;
            if (this.a.equals(n35Var.a) && this.b.equals(n35Var.b) && this.c.equals(n35Var.c) && this.d.equals(n35Var.d) && this.e == n35Var.e) {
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
