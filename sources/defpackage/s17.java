package defpackage;
public final class s17 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public s17(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final s17 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new s17(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b(s17 s17Var) {
        if (s17Var == null) {
            return false;
        }
        if (this == s17Var) {
            return true;
        }
        if (!this.a.equals(s17Var.a) || this.b != s17Var.b || this.c != s17Var.c || this.d != s17Var.d) {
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
        if (!(obj instanceof s17)) {
            return false;
        }
        s17 s17Var = (s17) obj;
        if (b(s17Var) && this.e == s17Var.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public s17(long j, Object obj) {
        this(obj, -1, -1, j, -1);
    }

    public s17(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public s17(Object obj) {
        this(-1L, obj);
    }
}
