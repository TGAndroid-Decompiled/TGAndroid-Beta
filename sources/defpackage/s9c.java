package defpackage;
public final class s9c {
    public static final s9c d = new s9c(new a12());
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final boolean b;
    public final boolean c;

    static {
        String str = dkc.a;
        e = "1";
        f = "2";
        g = "3";
    }

    public s9c(a12 a12Var) {
        this.a = a12Var.a;
        this.b = a12Var.b;
        this.c = a12Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && s9c.class == obj.getClass()) {
            s9c s9cVar = (s9c) obj;
            if (this.a == s9cVar.a && this.b == s9cVar.b && this.c == s9cVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a + 31) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0);
    }
}
