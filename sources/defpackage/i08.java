package defpackage;
public final class i08 {
    public final Object a;
    public int b;
    public final j08 c;

    public i08(j08 j08Var, int i) {
        this.c = j08Var;
        this.a = j08Var.a[i];
        this.b = i;
    }

    public final int a() {
        int i = this.b;
        Object obj = this.a;
        j08 j08Var = this.c;
        if (i == -1 || i >= j08Var.c || !n9f.a(obj, j08Var.a[i])) {
            this.b = j08Var.c(obj);
        }
        int i2 = this.b;
        if (i2 == -1) {
            return 0;
        }
        return j08Var.b[i2];
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i08) {
            i08 i08Var = (i08) obj;
            if (a() == i08Var.a() && n9f.a(this.a, i08Var.a)) {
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
