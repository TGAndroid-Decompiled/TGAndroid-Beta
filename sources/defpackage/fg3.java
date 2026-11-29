package defpackage;
public final class fg3 {
    public static final fg3 c = new fg3(new vi7((byte) 18));
    public static final String d;
    public static final String e;
    public final int a = 0;
    public final int b = 0;

    static {
        String str = ifc.a;
        d = "1";
        e = "2";
    }

    public fg3(vi7 vi7Var) {
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof fg3) {
                fg3 fg3Var = (fg3) obj;
                if (this.a == fg3Var.a && this.b == fg3Var.b) {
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
