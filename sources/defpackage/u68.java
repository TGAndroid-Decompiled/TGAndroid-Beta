package defpackage;
public final class u68 {
    public final Object a;
    public int b;
    public final v68 c;

    public u68(v68 v68Var, int i) {
        this.c = v68Var;
        this.a = v68Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        v68 v68Var = this.c;
        if (i == -1 || i >= v68Var.c || !pjf.a(obj, v68Var.a[i])) {
            this.b = v68Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return v68Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u68) {
            u68 u68Var = (u68) obj;
            if (a() == u68Var.a() && pjf.a(this.a, u68Var.a)) {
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
