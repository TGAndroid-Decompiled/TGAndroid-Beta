package defpackage;
public final class o08 {
    public final Object a;
    public int b;
    public final p08 c;

    public o08(p08 p08Var, int i) {
        this.c = p08Var;
        this.a = p08Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        p08 p08Var = this.c;
        if (i == -1 || i >= p08Var.c || !jxh.a(obj, p08Var.a[i])) {
            this.b = p08Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return p08Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof o08) {
            o08 o08Var = (o08) obj;
            if (a() == o08Var.a() && jxh.a(this.a, o08Var.a)) {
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
