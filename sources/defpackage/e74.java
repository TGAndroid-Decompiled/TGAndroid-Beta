package defpackage;
public abstract class e74 implements Runnable, Comparable, gr3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public e74(long j) {
        this.a = j;
    }

    public final axb b() {
        Object obj = this._heap;
        if (obj instanceof axb) {
            return (axb) obj;
        }
        return null;
    }

    public final int c(long j, f74 f74Var, g74 g74Var) {
        e74 e74Var;
        boolean z;
        synchronized (this) {
            if (this._heap == kkd.a) {
                return 2;
            }
            synchronized (f74Var) {
                e74[] e74VarArr = f74Var.a;
                if (e74VarArr != null) {
                    e74Var = e74VarArr[0];
                } else {
                    e74Var = null;
                }
                int i = g74.s;
                if (rx.a.getIntVolatile(g74Var, g74.n) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return 1;
                }
                if (e74Var == null) {
                    f74Var.c = j;
                } else {
                    long j2 = e74Var.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = f74Var.c;
                    if (j - j3 > 0) {
                        f74Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.a - j < 0) {
                    this.a = j;
                }
                f74Var.a(this);
                return 0;
            }
        }
    }

    @Override
    public final int compareTo(Object obj) {
        int i = ((this.a - ((e74) obj).a) > 0L ? 1 : ((this.a - ((e74) obj).a) == 0L ? 0 : -1));
        if (i > 0) {
            return 1;
        }
        if (i < 0) {
            return -1;
        }
        return 0;
    }

    public final void d(f74 f74Var) {
        if (this._heap != kkd.a) {
            this._heap = f74Var;
        } else {
            pf6.i("Failed requirement.");
        }
    }

    @Override
    public final void dispose() {
        f74 f74Var;
        synchronized (this) {
            Object obj = this._heap;
            ju5 ju5Var = kkd.a;
            if (obj == ju5Var) {
                return;
            }
            if (obj instanceof f74) {
                f74Var = (f74) obj;
            } else {
                f74Var = null;
            }
            if (f74Var != null) {
                f74Var.c(this);
            }
            this._heap = ju5Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}
