package defpackage;
public final class sb7 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public sb7(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final sb7 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new sb7(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b(sb7 sb7Var) {
        if (sb7Var == null) {
            return false;
        }
        if (this == sb7Var) {
            return true;
        }
        if (!this.a.equals(sb7Var.a) || this.b != sb7Var.b || this.c != sb7Var.c || this.d != sb7Var.d) {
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
        if (!(obj instanceof sb7)) {
            return false;
        }
        sb7 sb7Var = (sb7) obj;
        if (b(sb7Var) && this.e == sb7Var.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public sb7(long j, Object obj) {
        this(obj, -1, -1, j, -1);
    }

    public sb7(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public sb7(Object obj) {
        this(-1L, obj);
    }
}
