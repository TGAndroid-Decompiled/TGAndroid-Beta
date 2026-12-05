package defpackage;
public final class cx7 {
    public final Object a;
    public int b;
    public final dx7 c;

    public cx7(dx7 dx7Var, int i) {
        this.c = dx7Var;
        this.a = dx7Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        dx7 dx7Var = this.c;
        if (i == -1 || i >= dx7Var.c || !j3f.a(obj, dx7Var.a[i])) {
            this.b = dx7Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return dx7Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cx7) {
            cx7 cx7Var = (cx7) obj;
            if (a() == cx7Var.a() && j3f.a(this.a, cx7Var.a)) {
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
