package defpackage;
public final class bh3 {
    public static final bh3 c = new bh3(new ol7((byte) 18));
    public static final String d;
    public static final String e;
    public final int a = 0;
    public final int b = 0;

    static {
        String str = dkc.a;
        d = "1";
        e = "2";
    }

    public bh3(ol7 ol7Var) {
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof bh3) {
                bh3 bh3Var = (bh3) obj;
                if (this.a == bh3Var.a && this.b == bh3Var.b) {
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
