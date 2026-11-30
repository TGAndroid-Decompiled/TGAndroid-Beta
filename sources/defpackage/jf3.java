package defpackage;
public final class jf3 {
    public static final jf3 c = new jf3(new cj7((byte) 18));
    public static final String d;
    public static final String e;
    public final int a = 0;
    public final int b = 0;

    static {
        String str = egc.a;
        d = "1";
        e = "2";
    }

    public jf3(cj7 cj7Var) {
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof jf3) {
                jf3 jf3Var = (jf3) obj;
                if (this.a == jf3Var.a && this.b == jf3Var.b) {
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
