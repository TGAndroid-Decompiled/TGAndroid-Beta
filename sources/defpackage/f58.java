package defpackage;
public final class f58 {
    public final Object a;
    public int b;
    public final g58 c;

    public f58(g58 g58Var, int i) {
        this.c = g58Var;
        this.a = g58Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        g58 g58Var = this.c;
        if (i == -1 || i >= g58Var.c || !chf.a(obj, g58Var.a[i])) {
            this.b = g58Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return g58Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f58) {
            f58 f58Var = (f58) obj;
            if (a() == f58Var.a() && chf.a(this.a, f58Var.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        Object obj = this.a;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        return hashCode ^ a();
    }

    public final String toString() {
        String valueOf = String.valueOf(this.a);
        int a = a();
        if (a == 1) {
            return valueOf;
        }
        return valueOf + " x " + a;
    }
}
