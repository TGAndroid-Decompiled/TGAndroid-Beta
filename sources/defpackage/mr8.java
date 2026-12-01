package defpackage;
public final class mr8 {
    public final String a;
    public final String b;
    public final int c;

    public mr8(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.hashCode() + (str.hashCode() * 31);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof mr8) {
            mr8 mr8Var = (mr8) obj;
            if (this.a.equals(mr8Var.a) && this.b.equals(mr8Var.b)) {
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
