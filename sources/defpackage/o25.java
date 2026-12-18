package defpackage;
public final class o25 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final mk2 e;

    public o25(String str, String str2, String str3, String str4, mk2 mk2Var) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = mk2Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o25) {
            o25 o25Var = (o25) obj;
            if (this.a.equals(o25Var.a) && this.b.equals(o25Var.b) && this.c.equals(o25Var.c) && this.d.equals(o25Var.d) && this.e == o25Var.e) {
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
