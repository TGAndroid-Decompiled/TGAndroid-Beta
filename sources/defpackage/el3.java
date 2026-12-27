package defpackage;
public final class el3 {
    public static final el3 c = new el3(new zn2((byte) 19));
    public static final String d;
    public static final String e;
    public final int a = 0;
    public final int b = 0;

    static {
        String str = ghe.a;
        d = "1";
        e = "2";
    }

    public el3(zn2 zn2Var) {
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof el3) {
                el3 el3Var = (el3) obj;
                if (this.a == el3Var.a && this.b == el3Var.b) {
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
