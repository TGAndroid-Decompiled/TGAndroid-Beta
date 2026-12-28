package defpackage;
public final class dxe {
    public static final dxe d = new dxe(new y02());
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final boolean b;
    public final boolean c;

    static {
        String str = t7f.a;
        e = "1";
        f = "2";
        g = "3";
    }

    public dxe(y02 y02Var) {
        this.a = y02Var.a;
        this.b = y02Var.b;
        this.c = y02Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && dxe.class == obj.getClass()) {
            dxe dxeVar = (dxe) obj;
            if (this.a == dxeVar.a && this.b == dxeVar.b && this.c == dxeVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a + 31) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0);
    }
}
