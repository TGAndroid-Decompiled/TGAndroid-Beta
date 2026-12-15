package defpackage;
public final class ly4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final jj2 e;

    public ly4(String str, String str2, String str3, String str4, jj2 jj2Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = jj2Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ly4) {
            ly4 ly4Var = (ly4) obj;
            if (this.a.equals(ly4Var.a) && this.b.equals(ly4Var.b) && this.c.equals(ly4Var.c) && this.d.equals(ly4Var.d) && this.e == ly4Var.e) {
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
