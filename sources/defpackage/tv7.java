package defpackage;
public final class tv7 {
    public final Object a;
    public int b;
    public final uv7 c;

    public tv7(uv7 uv7Var, int i) {
        this.c = uv7Var;
        this.a = uv7Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        uv7 uv7Var = this.c;
        if (i == -1 || i >= uv7Var.c || !n1f.a(obj, uv7Var.a[i])) {
            this.b = uv7Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return uv7Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tv7) {
            tv7 tv7Var = (tv7) obj;
            if (a() == tv7Var.a() && n1f.a(this.a, tv7Var.a)) {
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
