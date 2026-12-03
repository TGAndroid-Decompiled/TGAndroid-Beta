package defpackage;
public final class bs8 {
    public final String a;
    public final String b;
    public final int c;

    public bs8(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.hashCode() + (str.hashCode() * 31);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bs8) {
            bs8 bs8Var = (bs8) obj;
            if (this.a.equals(bs8Var.a) && this.b.equals(bs8Var.b)) {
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
