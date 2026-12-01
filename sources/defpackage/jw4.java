package defpackage;
public final class jw4 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final bi2 e;

    public jw4(String str, String str2, String str3, String str4, bi2 bi2Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = bi2Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jw4) {
            jw4 jw4Var = (jw4) obj;
            if (this.a.equals(jw4Var.a) && this.b.equals(jw4Var.b) && this.c.equals(jw4Var.c) && this.d.equals(jw4Var.d) && this.e == jw4Var.e) {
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
