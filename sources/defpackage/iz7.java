package defpackage;
public final class iz7 {
    public final Object a;
    public int b;
    public final jz7 c;

    public iz7(jz7 jz7Var, int i) {
        this.c = jz7Var;
        this.a = jz7Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        jz7 jz7Var = this.c;
        if (i == -1 || i >= jz7Var.c || !qth.a(obj, jz7Var.a[i])) {
            this.b = jz7Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return jz7Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof iz7) {
            iz7 iz7Var = (iz7) obj;
            if (a() == iz7Var.a() && qth.a(this.a, iz7Var.a)) {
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
