package defpackage;
public final class m9c {
    public static final m9c d = new m9c(new v02());
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final boolean b;
    public final boolean c;

    static {
        String str = wjc.a;
        e = "1";
        f = "2";
        g = "3";
    }

    public m9c(v02 v02Var) {
        this.a = v02Var.a;
        this.b = v02Var.b;
        this.c = v02Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && m9c.class == obj.getClass()) {
            m9c m9cVar = (m9c) obj;
            if (this.a == m9cVar.a && this.b == m9cVar.b && this.c == m9cVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a + 31) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0);
    }
}
