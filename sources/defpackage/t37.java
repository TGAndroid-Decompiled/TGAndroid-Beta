package defpackage;
public final class t37 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public t37(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final t37 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new t37(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b(t37 t37Var) {
        if (t37Var == null) {
            return false;
        }
        if (this == t37Var) {
            return true;
        }
        if (!this.a.equals(t37Var.a) || this.b != t37Var.b || this.c != t37Var.c || this.d != t37Var.d) {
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
        if (!(obj instanceof t37)) {
            return false;
        }
        t37 t37Var = (t37) obj;
        if (b(t37Var) && this.e == t37Var.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public t37(long j, Object obj) {
        this(obj, -1, -1, j, -1);
    }

    public t37(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public t37(Object obj) {
        this(-1L, obj);
    }
}
