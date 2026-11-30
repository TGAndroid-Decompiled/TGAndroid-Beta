package defpackage;
public final class gf3 {
    public static final gf3 c = new gf3(new zh7((byte) 18));
    public static final String d;
    public static final String e;
    public final int a = 0;
    public final int b = 0;

    static {
        String str = xec.a;
        d = "1";
        e = "2";
    }

    public gf3(zh7 zh7Var) {
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof gf3) {
                gf3 gf3Var = (gf3) obj;
                if (this.a == gf3Var.a && this.b == gf3Var.b) {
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
