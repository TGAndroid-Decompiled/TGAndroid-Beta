package defpackage;
public final class jx7 {
    public final Object a;
    public int b;
    public final kx7 c;

    public jx7(kx7 kx7Var, int i) {
        this.c = kx7Var;
        this.a = kx7Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        kx7 kx7Var = this.c;
        if (i == -1 || i >= kx7Var.c || !n3f.a(obj, kx7Var.a[i])) {
            this.b = kx7Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return kx7Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jx7) {
            jx7 jx7Var = (jx7) obj;
            if (a() == jx7Var.a() && n3f.a(this.a, jx7Var.a)) {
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
