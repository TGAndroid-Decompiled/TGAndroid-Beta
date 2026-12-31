package defpackage;
public final class p8f {
    public static final p8f d = new p8f(new vz1());
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final boolean b;
    public final boolean c;

    static {
        String str = pjf.a;
        e = "1";
        f = "2";
        g = "3";
    }

    public p8f(vz1 vz1Var) {
        this.a = vz1Var.a;
        this.b = vz1Var.b;
        this.c = vz1Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && p8f.class == obj.getClass()) {
            p8f p8fVar = (p8f) obj;
            if (this.a == p8fVar.a && this.b == p8fVar.b && this.c == p8fVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a + 31) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0);
    }
}
