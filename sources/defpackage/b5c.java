package defpackage;
public final class b5c {
    public static final b5c d = new b5c(new t02());
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final boolean b;
    public final boolean c;

    static {
        String str = ifc.a;
        e = "1";
        f = "2";
        g = "3";
    }

    public b5c(t02 t02Var) {
        this.a = t02Var.a;
        this.b = t02Var.b;
        this.c = t02Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b5c.class == obj.getClass()) {
            b5c b5cVar = (b5c) obj;
            if (this.a == b5cVar.a && this.b == b5cVar.b && this.c == b5cVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a + 31) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0);
    }
}
