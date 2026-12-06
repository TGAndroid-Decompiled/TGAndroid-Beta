package defpackage;
public final class o10 {
    public static final o10 d = new Object().a();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public o10(n10 n10Var) {
        this.a = n10Var.a;
        this.b = n10Var.b;
        this.c = n10Var.c;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && o10.class == obj.getClass()) {
                o10 o10Var = (o10) obj;
                if (this.a == o10Var.a && this.b == o10Var.b && this.c == o10Var.c) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((this.a ? 1 : 0) << 2) + ((this.b ? 1 : 0) << 1) + (this.c ? 1 : 0);
    }
}
