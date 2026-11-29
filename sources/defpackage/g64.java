package defpackage;
public abstract class g64 implements Runnable, Comparable, lq3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public g64(long j) {
        this.a = j;
    }

    public final gub b() {
        Object obj = this._heap;
        if (obj instanceof gub) {
            return (gub) obj;
        }
        return null;
    }

    public final int c(long j, h64 h64Var, i64 i64Var) {
        g64 g64Var;
        boolean z;
        synchronized (this) {
            if (this._heap == bhd.a) {
                return 2;
            }
            synchronized (h64Var) {
                g64[] g64VarArr = h64Var.a;
                if (g64VarArr != null) {
                    g64Var = g64VarArr[0];
                } else {
                    g64Var = null;
                }
                int i = i64.s;
                if (fy.a.getIntVolatile(i64Var, i64.n) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return 1;
                }
                if (g64Var == null) {
                    h64Var.c = j;
                } else {
                    long j2 = g64Var.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = h64Var.c;
                    if (j - j3 > 0) {
                        h64Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.a - j < 0) {
                    this.a = j;
                }
                h64Var.a(this);
                return 0;
            }
        }
    }

    @Override
    public final int compareTo(Object obj) {
        int i = ((this.a - ((g64) obj).a) > 0L ? 1 : ((this.a - ((g64) obj).a) == 0L ? 0 : -1));
        if (i > 0) {
            return 1;
        }
        if (i < 0) {
            return -1;
        }
        return 0;
    }

    public final void d(h64 h64Var) {
        if (this._heap != bhd.a) {
            this._heap = h64Var;
        } else {
            no5.i("Failed requirement.");
        }
    }

    @Override
    public final void dispose() {
        h64 h64Var;
        synchronized (this) {
            Object obj = this._heap;
            ky5 ky5Var = bhd.a;
            if (obj == ky5Var) {
                return;
            }
            if (obj instanceof h64) {
                h64Var = (h64) obj;
            } else {
                h64Var = null;
            }
            if (h64Var != null) {
                h64Var.c(this);
            }
            this._heap = ky5Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}
