package defpackage;
public final class oy7 {
    public final Object a;
    public int b;
    public final py7 c;

    public oy7(py7 py7Var, int i) {
        this.c = py7Var;
        this.a = py7Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        py7 py7Var = this.c;
        if (i == -1 || i >= py7Var.c || !i4f.a(obj, py7Var.a[i])) {
            this.b = py7Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return py7Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof oy7) {
            oy7 oy7Var = (oy7) obj;
            if (a() == oy7Var.a() && i4f.a(this.a, oy7Var.a)) {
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
