package defpackage;
public final class gac {
    public static final gac d = new gac(new b12());
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final boolean b;
    public final boolean c;

    static {
        String str = nkc.a;
        e = "1";
        f = "2";
        g = "3";
    }

    public gac(b12 b12Var) {
        this.a = b12Var.a;
        this.b = b12Var.b;
        this.c = b12Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && gac.class == obj.getClass()) {
            gac gacVar = (gac) obj;
            if (this.a == gacVar.a && this.b == gacVar.b && this.c == gacVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a + 31) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0);
    }
}
