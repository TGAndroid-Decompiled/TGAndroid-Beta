package defpackage;
public final class d47 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public d47(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final d47 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new d47(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b(d47 d47Var) {
        if (d47Var == null) {
            return false;
        }
        if (this == d47Var) {
            return true;
        }
        if (!this.a.equals(d47Var.a) || this.b != d47Var.b || this.c != d47Var.c || this.d != d47Var.d) {
            return false;
        }
        return true;
    }

    public final boolean c() {
        if (this.b != -1) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d47)) {
            return false;
        }
        d47 d47Var = (d47) obj;
        if (b(d47Var) && this.e == d47Var.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public d47(long j, Object obj) {
        this(obj, -1, -1, j, -1);
    }

    public d47(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public d47(Object obj) {
        this(-1L, obj);
    }
}
