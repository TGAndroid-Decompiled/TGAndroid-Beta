package defpackage;
public final class vg3 {
    public static final vg3 c = new vg3(new il7((byte) 18));
    public static final String d;
    public static final String e;
    public final int a = 0;
    public final int b = 0;

    static {
        String str = wjc.a;
        d = "1";
        e = "2";
    }

    public vg3(il7 il7Var) {
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof vg3) {
                vg3 vg3Var = (vg3) obj;
                if (this.a == vg3Var.a && this.b == vg3Var.b) {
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
