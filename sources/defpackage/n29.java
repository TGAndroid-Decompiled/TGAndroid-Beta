package defpackage;
public final class n29 {
    public final String a;
    public final String b;
    public final int c;

    public n29(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = str2.hashCode() + (str.hashCode() * 31);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n29) {
            n29 n29Var = (n29) obj;
            if (this.a.equals(n29Var.a) && this.b.equals(n29Var.b)) {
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
