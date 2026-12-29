package defpackage;
public final class cx8 {
    public final String a;
    public final String b;
    public final int c;

    public cx8(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.hashCode() + (str.hashCode() * 31);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cx8) {
            cx8 cx8Var = (cx8) obj;
            if (this.a.equals(cx8Var.a) && this.b.equals(cx8Var.b)) {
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
