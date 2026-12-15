package defpackage;
public final class sv8 {
    public final String a;
    public final String b;
    public final int c;

    public sv8(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.hashCode() + (str.hashCode() * 31);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof sv8) {
            sv8 sv8Var = (sv8) obj;
            if (this.a.equals(sv8Var.a) && this.b.equals(sv8Var.b)) {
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
