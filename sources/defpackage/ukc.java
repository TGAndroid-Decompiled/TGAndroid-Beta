package defpackage;
public final class ukc {
    public static final ukc d = new ukc(new d22());
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final boolean b;
    public final boolean c;

    static {
        String str = ovc.a;
        e = "1";
        f = "2";
        g = "3";
    }

    public ukc(d22 d22Var) {
        this.a = d22Var.a;
        this.b = d22Var.b;
        this.c = d22Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ukc.class == obj.getClass()) {
            ukc ukcVar = (ukc) obj;
            if (this.a == ukcVar.a && this.b == ukcVar.b && this.c == ukcVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a + 31) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0);
    }
}
