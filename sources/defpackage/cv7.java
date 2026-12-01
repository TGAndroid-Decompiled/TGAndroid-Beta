package defpackage;
public final class cv7 {
    public final Object a;
    public int b;
    public final dv7 c;

    public cv7(dv7 dv7Var, int i) {
        this.c = dv7Var;
        this.a = dv7Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        dv7 dv7Var = this.c;
        if (i == -1 || i >= dv7Var.c || !p0f.a(obj, dv7Var.a[i])) {
            this.b = dv7Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return dv7Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cv7) {
            cv7 cv7Var = (cv7) obj;
            if (a() == cv7Var.a() && p0f.a(this.a, cv7Var.a)) {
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
