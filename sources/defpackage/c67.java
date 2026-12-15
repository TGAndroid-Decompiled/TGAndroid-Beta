package defpackage;
public final class c67 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public c67(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final c67 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new c67(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b(c67 c67Var) {
        if (c67Var == null) {
            return false;
        }
        if (this == c67Var) {
            return true;
        }
        if (!this.a.equals(c67Var.a) || this.b != c67Var.b || this.c != c67Var.c || this.d != c67Var.d) {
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
        if (!(obj instanceof c67)) {
            return false;
        }
        c67 c67Var = (c67) obj;
        if (b(c67Var) && this.e == c67Var.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public c67(long j, Object obj) {
        this(obj, -1, -1, j, -1);
    }

    public c67(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public c67(Object obj) {
        this(-1L, obj);
    }
}
