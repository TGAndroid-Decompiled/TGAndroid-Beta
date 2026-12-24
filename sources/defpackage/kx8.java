package defpackage;
public final class kx8 {
    public final String a;
    public final String b;
    public final int c;

    public kx8(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.hashCode() + (str.hashCode() * 31);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kx8) {
            kx8 kx8Var = (kx8) obj;
            if (this.a.equals(kx8Var.a) && this.b.equals(kx8Var.b)) {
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
