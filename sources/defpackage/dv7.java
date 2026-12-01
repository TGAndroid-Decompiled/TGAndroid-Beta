package defpackage;
public final class dv7 {
    public final Object a;
    public int b;
    public final ev7 c;

    public dv7(ev7 ev7Var, int i) {
        this.c = ev7Var;
        this.a = ev7Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        ev7 ev7Var = this.c;
        if (i == -1 || i >= ev7Var.c || !q0f.a(obj, ev7Var.a[i])) {
            this.b = ev7Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return ev7Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof dv7) {
            dv7 dv7Var = (dv7) obj;
            if (a() == dv7Var.a() && q0f.a(this.a, dv7Var.a)) {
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
