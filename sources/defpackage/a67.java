package defpackage;
public final class a67 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public a67(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final a67 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new a67(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b(a67 a67Var) {
        if (a67Var == null) {
            return false;
        }
        if (this == a67Var) {
            return true;
        }
        if (!this.a.equals(a67Var.a) || this.b != a67Var.b || this.c != a67Var.c || this.d != a67Var.d) {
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
        if (!(obj instanceof a67)) {
            return false;
        }
        a67 a67Var = (a67) obj;
        if (b(a67Var) && this.e == a67Var.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public a67(long j, Object obj) {
        this(obj, -1, -1, j, -1);
    }

    public a67(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public a67(Object obj) {
        this(-1L, obj);
    }
}
