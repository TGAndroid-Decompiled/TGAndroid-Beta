package defpackage;
public final class k37 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public k37(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final k37 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new k37(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b(k37 k37Var) {
        if (k37Var == null) {
            return false;
        }
        if (this == k37Var) {
            return true;
        }
        if (!this.a.equals(k37Var.a) || this.b != k37Var.b || this.c != k37Var.c || this.d != k37Var.d) {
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
        if (!(obj instanceof k37)) {
            return false;
        }
        k37 k37Var = (k37) obj;
        if (b(k37Var) && this.e == k37Var.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public k37(long j, Object obj) {
        this(obj, -1, -1, j, -1);
    }

    public k37(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public k37(Object obj) {
        this(-1L, obj);
    }
}
