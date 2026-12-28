package defpackage;
public abstract class i84 implements Runnable, Comparable, ts3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public i84(long j) {
        this.a = j;
    }

    public final fme b() {
        Object obj = this._heap;
        if (obj instanceof fme) {
            return (fme) obj;
        }
        return null;
    }

    public final int c(long j, j84 j84Var, k84 k84Var) {
        i84 i84Var;
        boolean z;
        synchronized (this) {
            if (this._heap == qbg.a) {
                return 2;
            }
            synchronized (j84Var) {
                i84[] i84VarArr = j84Var.a;
                if (i84VarArr != null) {
                    i84Var = i84VarArr[0];
                } else {
                    i84Var = null;
                }
                int i = k84.s;
                if (ny.a.getIntVolatile(k84Var, k84.n) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return 1;
                }
                if (i84Var == null) {
                    j84Var.c = j;
                } else {
                    long j2 = i84Var.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = j84Var.c;
                    if (j - j3 > 0) {
                        j84Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.a - j < 0) {
                    this.a = j;
                }
                j84Var.a(this);
                return 0;
            }
        }
    }

    @Override
    public final int compareTo(Object obj) {
        int i = ((this.a - ((i84) obj).a) > 0L ? 1 : ((this.a - ((i84) obj).a) == 0L ? 0 : -1));
        if (i > 0) {
            return 1;
        }
        if (i < 0) {
            return -1;
        }
        return 0;
    }

    public final void d(j84 j84Var) {
        if (this._heap != qbg.a) {
            this._heap = j84Var;
        } else {
            ji6.l("Failed requirement.");
        }
    }

    @Override
    public final void dispose() {
        j84 j84Var;
        synchronized (this) {
            Object obj = this._heap;
            lv2 lv2Var = qbg.a;
            if (obj == lv2Var) {
                return;
            }
            if (obj instanceof j84) {
                j84Var = (j84) obj;
            } else {
                j84Var = null;
            }
            if (j84Var != null) {
                j84Var.c(this);
            }
            this._heap = lv2Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}
