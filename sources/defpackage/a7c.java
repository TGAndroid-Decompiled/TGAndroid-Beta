package defpackage;
public final class a7c {
    public static final a7c d = new a7c(new i02());
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final boolean b;
    public final boolean c;

    static {
        String str = ghc.a;
        e = "1";
        f = "2";
        g = "3";
    }

    public a7c(i02 i02Var) {
        this.a = i02Var.a;
        this.b = i02Var.b;
        this.c = i02Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a7c.class == obj.getClass()) {
            a7c a7cVar = (a7c) obj;
            if (this.a == a7cVar.a && this.b == a7cVar.b && this.c == a7cVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a + 31) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0);
    }
}
