package defpackage;
public final class f7c {
    public static final f7c d = new f7c(new i02());
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final boolean b;
    public final boolean c;

    static {
        String str = mhc.a;
        e = "1";
        f = "2";
        g = "3";
    }

    public f7c(i02 i02Var) {
        this.a = i02Var.a;
        this.b = i02Var.b;
        this.c = i02Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f7c.class == obj.getClass()) {
            f7c f7cVar = (f7c) obj;
            if (this.a == f7cVar.a && this.b == f7cVar.b && this.c == f7cVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a + 31) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0);
    }
}
