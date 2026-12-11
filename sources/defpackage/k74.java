package defpackage;
public abstract class k74 implements Runnable, Comparable, nr3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public k74(long j) {
        this.a = j;
    }

    public final nzb b() {
        Object obj = this._heap;
        if (obj instanceof nzb) {
            return (nzb) obj;
        }
        return null;
    }

    public final int c(long j, l74 l74Var, m74 m74Var) {
        k74 k74Var;
        boolean z;
        synchronized (this) {
            if (this._heap == rmd.a) {
                return 2;
            }
            synchronized (l74Var) {
                k74[] k74VarArr = l74Var.a;
                if (k74VarArr != null) {
                    k74Var = k74VarArr[0];
                } else {
                    k74Var = null;
                }
                int i = m74.s;
                if (ay.a.getIntVolatile(m74Var, m74.n) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return 1;
                }
                if (k74Var == null) {
                    l74Var.c = j;
                } else {
                    long j2 = k74Var.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = l74Var.c;
                    if (j - j3 > 0) {
                        l74Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.a - j < 0) {
                    this.a = j;
                }
                l74Var.a(this);
                return 0;
            }
        }
    }

    @Override
    public final int compareTo(Object obj) {
        int i = ((this.a - ((k74) obj).a) > 0L ? 1 : ((this.a - ((k74) obj).a) == 0L ? 0 : -1));
        if (i > 0) {
            return 1;
        }
        if (i < 0) {
            return -1;
        }
        return 0;
    }

    public final void d(l74 l74Var) {
        if (this._heap != rmd.a) {
            this._heap = l74Var;
        } else {
            ih6.i("Failed requirement.");
        }
    }

    @Override
    public final void dispose() {
        l74 l74Var;
        synchronized (this) {
            Object obj = this._heap;
            qv2 qv2Var = rmd.a;
            if (obj == qv2Var) {
                return;
            }
            if (obj instanceof l74) {
                l74Var = (l74) obj;
            } else {
                l74Var = null;
            }
            if (l74Var != null) {
                l74Var.c(this);
            }
            this._heap = qv2Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}
