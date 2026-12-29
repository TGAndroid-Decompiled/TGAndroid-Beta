package defpackage;
public abstract class j84 implements Runnable, Comparable, us3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public j84(long j) {
        this.a = j;
    }

    public final dpe b() {
        Object obj = this._heap;
        if (obj instanceof dpe) {
            return (dpe) obj;
        }
        return null;
    }

    public final int c(long j, k84 k84Var, l84 l84Var) {
        j84 j84Var;
        boolean z;
        synchronized (this) {
            if (this._heap == cfg.a) {
                return 2;
            }
            synchronized (k84Var) {
                j84[] j84VarArr = k84Var.a;
                if (j84VarArr != null) {
                    j84Var = j84VarArr[0];
                } else {
                    j84Var = null;
                }
                int i = l84.s;
                if (ny.a.getIntVolatile(l84Var, l84.n) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return 1;
                }
                if (j84Var == null) {
                    k84Var.c = j;
                } else {
                    long j2 = j84Var.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = k84Var.c;
                    if (j - j3 > 0) {
                        k84Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.a - j < 0) {
                    this.a = j;
                }
                k84Var.a(this);
                return 0;
            }
        }
    }

    @Override
    public final int compareTo(Object obj) {
        int i = ((this.a - ((j84) obj).a) > 0L ? 1 : ((this.a - ((j84) obj).a) == 0L ? 0 : -1));
        if (i > 0) {
            return 1;
        }
        if (i < 0) {
            return -1;
        }
        return 0;
    }

    public final void d(k84 k84Var) {
        if (this._heap != cfg.a) {
            this._heap = k84Var;
        } else {
            ej6.j("Failed requirement.");
        }
    }

    @Override
    public final void dispose() {
        k84 k84Var;
        synchronized (this) {
            Object obj = this._heap;
            mv2 mv2Var = cfg.a;
            if (obj == mv2Var) {
                return;
            }
            if (obj instanceof k84) {
                k84Var = (k84) obj;
            } else {
                k84Var = null;
            }
            if (k84Var != null) {
                k84Var.c(this);
            }
            this._heap = mv2Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}
