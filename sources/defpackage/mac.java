package defpackage;
public final class mac {
    public static final mac d = new mac(new e12());
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final boolean b;
    public final boolean c;

    static {
        String str = wkc.a;
        e = "1";
        f = "2";
        g = "3";
    }

    public mac(e12 e12Var) {
        this.a = e12Var.a;
        this.b = e12Var.b;
        this.c = e12Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && mac.class == obj.getClass()) {
            mac macVar = (mac) obj;
            if (this.a == macVar.a && this.b == macVar.b && this.c == macVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a + 31) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0);
    }
}
