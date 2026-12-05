package defpackage;
public abstract class d74 implements Runnable, Comparable, gr3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public d74(long j) {
        this.a = j;
    }

    public final ryb b() {
        Object obj = this._heap;
        if (obj instanceof ryb) {
            return (ryb) obj;
        }
        return null;
    }

    public final int c(long j, e74 e74Var, f74 f74Var) {
        d74 d74Var;
        boolean z;
        synchronized (this) {
            if (this._heap == amd.a) {
                return 2;
            }
            synchronized (e74Var) {
                d74[] d74VarArr = e74Var.a;
                if (d74VarArr != null) {
                    d74Var = d74VarArr[0];
                } else {
                    d74Var = null;
                }
                int i = f74.s;
                if (rx.a.getIntVolatile(f74Var, f74.n) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return 1;
                }
                if (d74Var == null) {
                    e74Var.c = j;
                } else {
                    long j2 = d74Var.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = e74Var.c;
                    if (j - j3 > 0) {
                        e74Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.a - j < 0) {
                    this.a = j;
                }
                e74Var.a(this);
                return 0;
            }
        }
    }

    @Override
    public final int compareTo(Object obj) {
        int i = ((this.a - ((d74) obj).a) > 0L ? 1 : ((this.a - ((d74) obj).a) == 0L ? 0 : -1));
        if (i > 0) {
            return 1;
        }
        if (i < 0) {
            return -1;
        }
        return 0;
    }

    public final void d(e74 e74Var) {
        if (this._heap != amd.a) {
            this._heap = e74Var;
        } else {
            zf6.i("Failed requirement.");
        }
    }

    @Override
    public final void dispose() {
        e74 e74Var;
        synchronized (this) {
            Object obj = this._heap;
            ct8 ct8Var = amd.a;
            if (obj == ct8Var) {
                return;
            }
            if (obj instanceof e74) {
                e74Var = (e74) obj;
            } else {
                e74Var = null;
            }
            if (e74Var != null) {
                e74Var.c(this);
            }
            this._heap = ct8Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}
