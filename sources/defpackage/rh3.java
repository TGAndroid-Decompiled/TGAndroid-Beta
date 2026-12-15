package defpackage;
public final class rh3 {
    public static final rh3 c = new rh3(new in7((byte) 18));
    public static final String d;
    public static final String e;
    public final int a = 0;
    public final int b = 0;

    static {
        String str = pmc.a;
        d = "1";
        e = "2";
    }

    public rh3(in7 in7Var) {
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof rh3) {
                rh3 rh3Var = (rh3) obj;
                if (this.a == rh3Var.a && this.b == rh3Var.b) {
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
