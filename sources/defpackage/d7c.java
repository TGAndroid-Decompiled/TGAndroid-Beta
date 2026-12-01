package defpackage;
public final class d7c {
    public static final d7c d = new d7c(new i02());
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final boolean b;
    public final boolean c;

    static {
        String str = jhc.a;
        e = "1";
        f = "2";
        g = "3";
    }

    public d7c(i02 i02Var) {
        this.a = i02Var.a;
        this.b = i02Var.b;
        this.c = i02Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d7c.class == obj.getClass()) {
            d7c d7cVar = (d7c) obj;
            if (this.a == d7cVar.a && this.b == d7cVar.b && this.c == d7cVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a + 31) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0);
    }
}
