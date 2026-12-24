package defpackage;
public final class f77 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public f77(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final f77 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new f77(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b(f77 f77Var) {
        if (f77Var == null) {
            return false;
        }
        if (this == f77Var) {
            return true;
        }
        if (!this.a.equals(f77Var.a) || this.b != f77Var.b || this.c != f77Var.c || this.d != f77Var.d) {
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
        if (!(obj instanceof f77)) {
            return false;
        }
        f77 f77Var = (f77) obj;
        if (b(f77Var) && this.e == f77Var.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public f77(long j, Object obj) {
        this(obj, -1, -1, j, -1);
    }

    public f77(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public f77(Object obj) {
        this(-1L, obj);
    }
}
