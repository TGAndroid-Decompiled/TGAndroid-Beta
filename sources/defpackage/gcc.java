package defpackage;
public final class gcc {
    public static final gcc d = new gcc(new b12());
    public static final String e;
    public static final String f;
    public static final String g;
    public final int a;
    public final boolean b;
    public final boolean c;

    static {
        String str = nmc.a;
        e = "1";
        f = "2";
        g = "3";
    }

    public gcc(b12 b12Var) {
        this.a = b12Var.a;
        this.b = b12Var.b;
        this.c = b12Var.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && gcc.class == obj.getClass()) {
            gcc gccVar = (gcc) obj;
            if (this.a == gccVar.a && this.b == gccVar.b && this.c == gccVar.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.a + 31) * 31) + (this.b ? 1 : 0)) * 31) + (this.c ? 1 : 0);
    }
}
