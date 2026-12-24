package defpackage;
public final class ll3 {
    public static final ll3 c = new ll3(new ho2((byte) 19));
    public static final String d;
    public static final String e;
    public final int a = 0;
    public final int b = 0;

    static {
        String str = ayc.a;
        d = "1";
        e = "2";
    }

    public ll3(ho2 ho2Var) {
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ll3) {
                ll3 ll3Var = (ll3) obj;
                if (this.a == ll3Var.a && this.b == ll3Var.b) {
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
