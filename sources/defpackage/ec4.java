package defpackage;
public abstract class ec4 implements Runnable, Comparable, aw3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public ec4(long j) {
        this.a = j;
    }

    public final wbc b() {
        Object obj = this._heap;
        if (obj instanceof wbc) {
            return (wbc) obj;
        }
        return null;
    }

    public final int c(long j, fc4 fc4Var, gc4 gc4Var) {
        ec4 ec4Var;
        boolean z;
        synchronized (this) {
            if (this._heap == q1e.a) {
                return 2;
            }
            synchronized (fc4Var) {
                ec4[] ec4VarArr = fc4Var.a;
                if (ec4VarArr != null) {
                    ec4Var = ec4VarArr[0];
                } else {
                    ec4Var = null;
                }
                int i = gc4.s;
                if (ez.a.getIntVolatile(gc4Var, gc4.n) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return 1;
                }
                if (ec4Var == null) {
                    fc4Var.c = j;
                } else {
                    long j2 = ec4Var.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = fc4Var.c;
                    if (j - j3 > 0) {
                        fc4Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.a - j < 0) {
                    this.a = j;
                }
                fc4Var.a(this);
                return 0;
            }
        }
    }

    @Override
    public final int compareTo(Object obj) {
        int i = ((this.a - ((ec4) obj).a) > 0L ? 1 : ((this.a - ((ec4) obj).a) == 0L ? 0 : -1));
        if (i > 0) {
            return 1;
        }
        if (i < 0) {
            return -1;
        }
        return 0;
    }

    public final void d(fc4 fc4Var) {
        if (this._heap != q1e.a) {
            this._heap = fc4Var;
        } else {
            wo6.j("Failed requirement.");
        }
    }

    @Override
    public final void dispose() {
        fc4 fc4Var;
        synchronized (this) {
            Object obj = this._heap;
            e36 e36Var = q1e.a;
            if (obj == e36Var) {
                return;
            }
            if (obj instanceof fc4) {
                fc4Var = (fc4) obj;
            } else {
                fc4Var = null;
            }
            if (fc4Var != null) {
                fc4Var.c(this);
            }
            this._heap = e36Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}
