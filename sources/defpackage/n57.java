package defpackage;
public final class n57 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public n57(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final n57 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new n57(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b(n57 n57Var) {
        if (n57Var == null) {
            return false;
        }
        if (this == n57Var) {
            return true;
        }
        if (!this.a.equals(n57Var.a) || this.b != n57Var.b || this.c != n57Var.c || this.d != n57Var.d) {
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
        if (!(obj instanceof n57)) {
            return false;
        }
        n57 n57Var = (n57) obj;
        if (b(n57Var) && this.e == n57Var.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public n57(long j, Object obj) {
        this(obj, -1, -1, j, -1);
    }

    public n57(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public n57(Object obj) {
        this(-1L, obj);
    }
}
