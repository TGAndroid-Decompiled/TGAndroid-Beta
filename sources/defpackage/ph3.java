package defpackage;
public final class ph3 {
    public static final ph3 c = new ph3(new mo7((byte) 18));
    public static final String d;
    public static final String e;
    public final int a = 0;
    public final int b = 0;

    static {
        String str = spc.a;
        d = "1";
        e = "2";
    }

    public ph3(mo7 mo7Var) {
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ph3) {
                ph3 ph3Var = (ph3) obj;
                if (this.a == ph3Var.a && this.b == ph3Var.b) {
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
