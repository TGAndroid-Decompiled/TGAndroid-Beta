package defpackage;
public final class h77 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public h77(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final h77 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new h77(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b(h77 h77Var) {
        if (h77Var == null) {
            return false;
        }
        if (this == h77Var) {
            return true;
        }
        if (!this.a.equals(h77Var.a) || this.b != h77Var.b || this.c != h77Var.c || this.d != h77Var.d) {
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
        if (!(obj instanceof h77)) {
            return false;
        }
        h77 h77Var = (h77) obj;
        if (b(h77Var) && this.e == h77Var.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public h77(long j, Object obj) {
        this(obj, -1, -1, j, -1);
    }

    public h77(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public h77(Object obj) {
        this(-1L, obj);
    }
}
