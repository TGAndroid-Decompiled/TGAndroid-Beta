package defpackage;
public final class qc7 {
    public final Object a;
    public final int b;
    public final int c;
    public final long d;
    public final int e;

    public qc7(Object obj, int i, int i2, long j, int i3) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = j;
        this.e = i3;
    }

    public final qc7 a(Object obj) {
        if (this.a.equals(obj)) {
            return this;
        }
        return new qc7(obj, this.b, this.c, this.d, this.e);
    }

    public final boolean b(qc7 qc7Var) {
        if (qc7Var == null) {
            return false;
        }
        if (this == qc7Var) {
            return true;
        }
        if (!this.a.equals(qc7Var.a) || this.b != qc7Var.b || this.c != qc7Var.c || this.d != qc7Var.d) {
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
        if (!(obj instanceof qc7)) {
            return false;
        }
        qc7 qc7Var = (qc7) obj;
        if (b(qc7Var) && this.e == qc7Var.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((this.a.hashCode() + 527) * 31) + this.b) * 31) + this.c) * 31) + ((int) this.d)) * 31) + this.e;
    }

    public qc7(long j, Object obj) {
        this(obj, -1, -1, j, -1);
    }

    public qc7(Object obj, long j, int i) {
        this(obj, -1, -1, j, i);
    }

    public qc7(Object obj) {
        this(-1L, obj);
    }
}
