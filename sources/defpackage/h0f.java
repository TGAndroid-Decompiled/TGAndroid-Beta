package defpackage;
public final class h0f {
    public static final h0f d = new h0f(new z02());
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final boolean b;
    public final boolean c;

    static {
        String str = lbf.a;
        e = "1";
        f = "2";
        g = "3";
    }

    public h0f(z02 z02Var) {
        this.a = z02Var.a;
        this.b = z02Var.b;
        this.c = z02Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && h0f.class == obj.getClass()) {
            h0f h0fVar = (h0f) obj;
            if (this.a == h0fVar.a && this.b == h0fVar.b && this.c == h0fVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a + 31) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0);
    }
}
