package defpackage;
public final class at7 {
    public final Object a;
    public int b;
    public final bt7 c;

    public at7(bt7 bt7Var, int i) {
        this.c = bt7Var;
        this.a = bt7Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        bt7 bt7Var = this.c;
        if (i == -1 || i >= bt7Var.c || !eye.a(obj, bt7Var.a[i])) {
            this.b = bt7Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return bt7Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof at7) {
            at7 at7Var = (at7) obj;
            if (a() == at7Var.a() && eye.a(this.a, at7Var.a)) {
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
