package defpackage;
public final class mv4 {
    public final String a;
    public final String b;
    public final String c;

    public mv4(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof mv4) {
            mv4 mv4Var = (mv4) obj;
            if (this.a.equals(mv4Var.a) && this.b.equals(mv4Var.b) && this.c.equals(mv4Var.c)) {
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
