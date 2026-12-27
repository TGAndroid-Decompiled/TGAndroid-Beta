package defpackage;
public final class p68 {
    public final Object a;
    public int b;
    public final q68 c;

    public p68(q68 q68Var, int i) {
        this.c = q68Var;
        this.a = q68Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        q68 q68Var = this.c;
        if (i == -1 || i >= q68Var.c || !z2h.a(obj, q68Var.a[i])) {
            this.b = q68Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return q68Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p68) {
            p68 p68Var = (p68) obj;
            if (a() == p68Var.a() && z2h.a(this.a, p68Var.a)) {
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
