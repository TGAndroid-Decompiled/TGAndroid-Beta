package defpackage;
public abstract class i64 implements Runnable, Comparable, kq3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public i64(long j) {
        this.a = j;
    }

    public final dwb b() {
        Object obj = this._heap;
        if (obj instanceof dwb) {
            return (dwb) obj;
        }
        return null;
    }

    public final int c(long j, j64 j64Var, k64 k64Var) {
        i64 i64Var;
        boolean z;
        synchronized (this) {
            if (this._heap == hjd.a) {
                return 2;
            }
            synchronized (j64Var) {
                i64[] i64VarArr = j64Var.a;
                if (i64VarArr != null) {
                    i64Var = i64VarArr[0];
                } else {
                    i64Var = null;
                }
                int i = k64.s;
                if (dx.a.getIntVolatile(k64Var, k64.n) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return 1;
                }
                if (i64Var == null) {
                    j64Var.c = j;
                } else {
                    long j2 = i64Var.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = j64Var.c;
                    if (j - j3 > 0) {
                        j64Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.a - j < 0) {
                    this.a = j;
                }
                j64Var.a(this);
                return 0;
            }
        }
    }

    @Override
    public final int compareTo(Object obj) {
        int i = ((this.a - ((i64) obj).a) > 0L ? 1 : ((this.a - ((i64) obj).a) == 0L ? 0 : -1));
        if (i > 0) {
            return 1;
        }
        if (i < 0) {
            return -1;
        }
        return 0;
    }

    public final void d(j64 j64Var) {
        if (this._heap != hjd.a) {
            this._heap = j64Var;
        } else {
            te6.j("Failed requirement.");
        }
    }

    @Override
    public final void dispose() {
        j64 j64Var;
        synchronized (this) {
            Object obj = this._heap;
            yd3 yd3Var = hjd.a;
            if (obj == yd3Var) {
                return;
            }
            if (obj instanceof j64) {
                j64Var = (j64) obj;
            } else {
                j64Var = null;
            }
            if (j64Var != null) {
                j64Var.c(this);
            }
            this._heap = yd3Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}
