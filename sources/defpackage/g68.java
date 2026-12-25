package defpackage;
public final class g68 {
    public final Object a;
    public int b;
    public final h68 c;

    public g68(h68 h68Var, int i) {
        this.c = h68Var;
        this.a = h68Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        h68 h68Var = this.c;
        if (i == -1 || i >= h68Var.c || !kif.a(obj, h68Var.a[i])) {
            this.b = h68Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return h68Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g68) {
            g68 g68Var = (g68) obj;
            if (a() == g68Var.a() && kif.a(this.a, g68Var.a)) {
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
