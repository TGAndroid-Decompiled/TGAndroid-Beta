package defpackage;
public final class r4c {
    public static final r4c d = new r4c(new xz1());
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final boolean b;
    public final boolean c;

    static {
        String str = xec.a;
        e = "1";
        f = "2";
        g = "3";
    }

    public r4c(xz1 xz1Var) {
        this.a = xz1Var.a;
        this.b = xz1Var.b;
        this.c = xz1Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && r4c.class == obj.getClass()) {
            r4c r4cVar = (r4c) obj;
            if (this.a == r4cVar.a && this.b == r4cVar.b && this.c == r4cVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a + 31) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0);
    }
}
