package defpackage;
public final class cg3 {
    public static final cg3 c = new cg3(new ck7((byte) 18));
    public static final String d;
    public static final String e;
    public final int a = 0;
    public final int b = 0;

    static {
        String str = ghc.a;
        d = "1";
        e = "2";
    }

    public cg3(ck7 ck7Var) {
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof cg3) {
                cg3 cg3Var = (cg3) obj;
                if (this.a == cg3Var.a && this.b == cg3Var.b) {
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
