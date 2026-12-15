package defpackage;
public abstract class b84 implements Runnable, Comparable, es3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public b84(long j) {
        this.a = j;
    }

    public final p1c b() {
        Object obj = this._heap;
        if (obj instanceof p1c) {
            return (p1c) obj;
        }
        return null;
    }

    public final int c(long j, c84 c84Var, d84 d84Var) {
        b84 b84Var;
        boolean z;
        synchronized (this) {
            if (this._heap == xod.a) {
                return 2;
            }
            synchronized (c84Var) {
                b84[] b84VarArr = c84Var.a;
                if (b84VarArr != null) {
                    b84Var = b84VarArr[0];
                } else {
                    b84Var = null;
                }
                int i = d84.s;
                if (cy.a.getIntVolatile(d84Var, d84.n) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return 1;
                }
                if (b84Var == null) {
                    c84Var.c = j;
                } else {
                    long j2 = b84Var.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = c84Var.c;
                    if (j - j3 > 0) {
                        c84Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.a - j < 0) {
                    this.a = j;
                }
                c84Var.a(this);
                return 0;
            }
        }
    }

    @Override
    public final int compareTo(Object obj) {
        int i = ((this.a - ((b84) obj).a) > 0L ? 1 : ((this.a - ((b84) obj).a) == 0L ? 0 : -1));
        if (i > 0) {
            return 1;
        }
        if (i < 0) {
            return -1;
        }
        return 0;
    }

    public final void d(c84 c84Var) {
        if (this._heap != xod.a) {
            this._heap = c84Var;
        } else {
            ji6.j("Failed requirement.");
        }
    }

    @Override
    public final void dispose() {
        c84 c84Var;
        synchronized (this) {
            Object obj = this._heap;
            bl9 bl9Var = xod.a;
            if (obj == bl9Var) {
                return;
            }
            if (obj instanceof c84) {
                c84Var = (c84) obj;
            } else {
                c84Var = null;
            }
            if (c84Var != null) {
                c84Var.c(this);
            }
            this._heap = bl9Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}
