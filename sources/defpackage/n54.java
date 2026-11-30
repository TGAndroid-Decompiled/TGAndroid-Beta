package defpackage;
public abstract class n54 implements Runnable, Comparable, rp3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public n54(long j) {
        this.a = j;
    }

    public final bvb b() {
        Object obj = this._heap;
        if (obj instanceof bvb) {
            return (bvb) obj;
        }
        return null;
    }

    public final int c(long j, o54 o54Var, p54 p54Var) {
        n54 n54Var;
        boolean z;
        synchronized (this) {
            if (this._heap == hid.a) {
                return 2;
            }
            synchronized (o54Var) {
                n54[] n54VarArr = o54Var.a;
                if (n54VarArr != null) {
                    n54Var = n54VarArr[0];
                } else {
                    n54Var = null;
                }
                int i = p54.s;
                if (ex.a.getIntVolatile(p54Var, p54.n) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return 1;
                }
                if (n54Var == null) {
                    o54Var.c = j;
                } else {
                    long j2 = n54Var.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = o54Var.c;
                    if (j - j3 > 0) {
                        o54Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.a - j < 0) {
                    this.a = j;
                }
                o54Var.a(this);
                return 0;
            }
        }
    }

    @Override
    public final int compareTo(Object obj) {
        int i = ((this.a - ((n54) obj).a) > 0L ? 1 : ((this.a - ((n54) obj).a) == 0L ? 0 : -1));
        if (i > 0) {
            return 1;
        }
        if (i < 0) {
            return -1;
        }
        return 0;
    }

    public final void d(o54 o54Var) {
        if (this._heap != hid.a) {
            this._heap = o54Var;
        } else {
            wd6.i("Failed requirement.");
        }
    }

    @Override
    public final void dispose() {
        o54 o54Var;
        synchronized (this) {
            Object obj = this._heap;
            sy5 sy5Var = hid.a;
            if (obj == sy5Var) {
                return;
            }
            if (obj instanceof o54) {
                o54Var = (o54) obj;
            } else {
                o54Var = null;
            }
            if (o54Var != null) {
                o54Var.c(this);
            }
            this._heap = sy5Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}
