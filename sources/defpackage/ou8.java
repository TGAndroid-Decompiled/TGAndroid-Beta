package defpackage;
public final class ou8 {
    public final String a;
    public final String b;
    public final int c;

    public ou8(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.hashCode() + (str.hashCode() * 31);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ou8) {
            ou8 ou8Var = (ou8) obj;
            if (this.a.equals(ou8Var.a) && this.b.equals(ou8Var.b)) {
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
