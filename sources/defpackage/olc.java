package defpackage;
public final class olc {
    public static final olc d = new olc(new y22());
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final boolean b;
    public final boolean c;

    static {
        String str = swc.a;
        e = "1";
        f = "2";
        g = "3";
    }

    public olc(y22 y22Var) {
        this.a = y22Var.a;
        this.b = y22Var.b;
        this.c = y22Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && olc.class == obj.getClass()) {
            olc olcVar = (olc) obj;
            if (this.a == olcVar.a && this.b == olcVar.b && this.c == olcVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a + 31) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0);
    }
}
