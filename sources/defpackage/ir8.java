package defpackage;
public final class ir8 {
    public final String a;
    public final String b;
    public final int c;

    public ir8(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.hashCode() + (str.hashCode() * 31);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ir8) {
            ir8 ir8Var = (ir8) obj;
            if (this.a.equals(ir8Var.a) && this.b.equals(ir8Var.b)) {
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
