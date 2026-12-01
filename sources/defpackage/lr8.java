package defpackage;
public final class lr8 {
    public final String a;
    public final String b;
    public final int c;

    public lr8(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.hashCode() + (str.hashCode() * 31);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof lr8) {
            lr8 lr8Var = (lr8) obj;
            if (this.a.equals(lr8Var.a) && this.b.equals(lr8Var.b)) {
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
