package defpackage;
public final class cz7 {
    public final Object a;
    public int b;
    public final dz7 c;

    public cz7(dz7 dz7Var, int i) {
        this.c = dz7Var;
        this.a = dz7Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        dz7 dz7Var = this.c;
        if (i == -1 || i >= dz7Var.c || !i6f.a(obj, dz7Var.a[i])) {
            this.b = dz7Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return dz7Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cz7) {
            cz7 cz7Var = (cz7) obj;
            if (a() == cz7Var.a() && i6f.a(this.a, cz7Var.a)) {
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
