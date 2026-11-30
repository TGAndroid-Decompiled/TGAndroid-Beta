package defpackage;
public final class qs7 {
    public final Object a;
    public int b;
    public final rs7 c;

    public qs7(rs7 rs7Var, int i) {
        this.c = rs7Var;
        this.a = rs7Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        rs7 rs7Var = this.c;
        if (i == -1 || i >= rs7Var.c || !sxe.a(obj, rs7Var.a[i])) {
            this.b = rs7Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return rs7Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qs7) {
            qs7 qs7Var = (qs7) obj;
            if (a() == qs7Var.a() && sxe.a(this.a, qs7Var.a)) {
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
