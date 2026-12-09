package defpackage;
public final class gh3 {
    public static final gh3 c = new gh3(new um7((byte) 18));
    public static final String d;
    public static final String e;
    public final int a = 0;
    public final int b = 0;

    static {
        String str = wkc.a;
        d = "1";
        e = "2";
    }

    public gh3(um7 um7Var) {
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof gh3) {
                gh3 gh3Var = (gh3) obj;
                if (this.a == gh3Var.a && this.b == gh3Var.b) {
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
