package defpackage;
public final class as8 {
    public final String a;
    public final String b;
    public final int c;

    public as8(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.hashCode() + (str.hashCode() * 31);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof as8) {
            as8 as8Var = (as8) obj;
            if (this.a.equals(as8Var.a) && this.b.equals(as8Var.b)) {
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
