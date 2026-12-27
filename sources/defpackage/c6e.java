package defpackage;
public final class c6e {
    public static final c6e d = new c6e(new t22());
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final boolean b;
    public final boolean c;

    static {
        String str = ghe.a;
        e = "1";
        f = "2";
        g = "3";
    }

    public c6e(t22 t22Var) {
        this.a = t22Var.a;
        this.b = t22Var.b;
        this.c = t22Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c6e.class == obj.getClass()) {
            c6e c6eVar = (c6e) obj;
            if (this.a == c6eVar.a && this.b == c6eVar.b && this.c == c6eVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a + 31) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0);
    }
}
