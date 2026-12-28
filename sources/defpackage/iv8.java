package defpackage;
public final class iv8 {
    public final String a;
    public final String b;
    public final int c;

    public iv8(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.hashCode() + (str.hashCode() * 31);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof iv8) {
            iv8 iv8Var = (iv8) obj;
            if (this.a.equals(iv8Var.a) && this.b.equals(iv8Var.b)) {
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
