package defpackage;
public final class fh3 {
    public static final fh3 c = new fh3(new hm7((byte) 18));
    public static final String d;
    public static final String e;
    public final int a = 0;
    public final int b = 0;

    static {
        String str = nkc.a;
        d = "1";
        e = "2";
    }

    public fh3(hm7 hm7Var) {
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof fh3) {
                fh3 fh3Var = (fh3) obj;
                if (this.a == fh3Var.a && this.b == fh3Var.b) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((16337 + this.a) * 31) + this.b) * 31;
    }
}
