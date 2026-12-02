package defpackage;
public final class s37 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public s37(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final s37 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new s37(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b(s37 s37Var) {
        if (s37Var == null) {
            return false;
        }
        if (this == s37Var) {
            return true;
        }
        if (!this.a.equals(s37Var.a) || this.b != s37Var.b || this.c != s37Var.c || this.d != s37Var.d) {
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
        if (!(obj instanceof s37)) {
            return false;
        }
        s37 s37Var = (s37) obj;
        if (b(s37Var) && this.e == s37Var.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public s37(long j, Object obj) {
        this(obj, -1, -1, j, -1);
    }

    public s37(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public s37(Object obj) {
        this(-1L, obj);
    }
}
