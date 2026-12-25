package defpackage;
public abstract class cc4 implements Runnable, Comparable, yv3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public cc4(long j) {
        this.a = j;
    }

    public final nac b() {
        Object obj = this._heap;
        if (obj instanceof nac) {
            return (nac) obj;
        }
        return null;
    }

    public final int c(long j, dc4 dc4Var, ec4 ec4Var) {
        cc4 cc4Var;
        boolean z;
        synchronized (this) {
            if (this._heap == k0e.a) {
                return 2;
            }
            synchronized (dc4Var) {
                cc4[] cc4VarArr = dc4Var.a;
                if (cc4VarArr != null) {
                    cc4Var = cc4VarArr[0];
                } else {
                    cc4Var = null;
                }
                int i = ec4.s;
                if (ez.a.getIntVolatile(ec4Var, ec4.n) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return 1;
                }
                if (cc4Var == null) {
                    dc4Var.c = j;
                } else {
                    long j2 = cc4Var.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = dc4Var.c;
                    if (j - j3 > 0) {
                        dc4Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.a - j < 0) {
                    this.a = j;
                }
                dc4Var.a(this);
                return 0;
            }
        }
    }

    @Override
    public final int compareTo(Object obj) {
        int i = ((this.a - ((cc4) obj).a) > 0L ? 1 : ((this.a - ((cc4) obj).a) == 0L ? 0 : -1));
        if (i > 0) {
            return 1;
        }
        if (i < 0) {
            return -1;
        }
        return 0;
    }

    public final void d(dc4 dc4Var) {
        if (this._heap != k0e.a) {
            this._heap = dc4Var;
        } else {
            to6.k("Failed requirement.");
        }
    }

    @Override
    public final void dispose() {
        dc4 dc4Var;
        synchronized (this) {
            Object obj = this._heap;
            a36 a36Var = k0e.a;
            if (obj == a36Var) {
                return;
            }
            if (obj instanceof dc4) {
                dc4Var = (dc4) obj;
            } else {
                dc4Var = null;
            }
            if (dc4Var != null) {
                dc4Var.c(this);
            }
            this._heap = a36Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}
