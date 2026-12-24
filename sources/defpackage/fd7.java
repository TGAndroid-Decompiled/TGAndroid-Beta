package defpackage;
public final class fd7 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public fd7(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final fd7 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new fd7(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b(fd7 fd7Var) {
        if (fd7Var == null) {
            return false;
        }
        if (this == fd7Var) {
            return true;
        }
        if (!this.a.equals(fd7Var.a) || this.b != fd7Var.b || this.c != fd7Var.c || this.d != fd7Var.d) {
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
        if (!(obj instanceof fd7)) {
            return false;
        }
        fd7 fd7Var = (fd7) obj;
        if (b(fd7Var) && this.e == fd7Var.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public fd7(long j, Object obj) {
        this(obj, -1, -1, j, -1);
    }

    public fd7(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public fd7(Object obj) {
        this(-1L, obj);
    }
}
