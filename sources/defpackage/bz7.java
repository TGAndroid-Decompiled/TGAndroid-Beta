package defpackage;
public final class bz7 {
    public final Object a;
    public int b;
    public final cz7 c;

    public bz7(cz7 cz7Var, int i) {
        this.c = cz7Var;
        this.a = cz7Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        cz7 cz7Var = this.c;
        if (i == -1 || i >= cz7Var.c || !g6f.a(obj, cz7Var.a[i])) {
            this.b = cz7Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return cz7Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof bz7) {
            bz7 bz7Var = (bz7) obj;
            if (a() == bz7Var.a() && g6f.a(this.a, bz7Var.a)) {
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
