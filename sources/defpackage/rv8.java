package defpackage;
public final class rv8 {
    public final String a;
    public final String b;
    public final int c;

    public rv8(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.hashCode() + (str.hashCode() * 31);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rv8) {
            rv8 rv8Var = (rv8) obj;
            if (this.a.equals(rv8Var.a) && this.b.equals(rv8Var.b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.c;
    }
}
