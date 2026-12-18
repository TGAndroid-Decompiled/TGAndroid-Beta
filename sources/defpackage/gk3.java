package defpackage;
public final class gk3 {
    public static final gk3 c = new gk3(new en2((byte) 19));
    public static final String d;
    public static final String e;
    public final int a = 0;
    public final int b = 0;

    static {
        String str = ovc.a;
        d = "1";
        e = "2";
    }

    public gk3(en2 en2Var) {
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof gk3) {
                gk3 gk3Var = (gk3) obj;
                if (this.a == gk3Var.a && this.b == gk3Var.b) {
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
