package defpackage;
public final class hq8 {
    public final String a;
    public final String b;
    public final int c;

    public hq8(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.hashCode() + (str.hashCode() * 31);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hq8) {
            hq8 hq8Var = (hq8) obj;
            if (this.a.equals(hq8Var.a) && this.b.equals(hq8Var.b)) {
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
