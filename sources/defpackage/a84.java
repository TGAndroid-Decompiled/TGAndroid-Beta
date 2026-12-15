package defpackage;
public abstract class a84 implements Runnable, Comparable, ds3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public a84(long j) {
        this.a = j;
    }

    public final l1c b() {
        Object obj = this._heap;
        if (obj instanceof l1c) {
            return (l1c) obj;
        }
        return null;
    }

    public final int c(long j, b84 b84Var, c84 c84Var) {
        a84 a84Var;
        boolean z;
        synchronized (this) {
            if (this._heap == tod.a) {
                return 2;
            }
            synchronized (b84Var) {
                a84[] a84VarArr = b84Var.a;
                if (a84VarArr != null) {
                    a84Var = a84VarArr[0];
                } else {
                    a84Var = null;
                }
                int i = c84.s;
                if (cy.a.getIntVolatile(c84Var, c84.n) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return 1;
                }
                if (a84Var == null) {
                    b84Var.c = j;
                } else {
                    long j2 = a84Var.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = b84Var.c;
                    if (j - j3 > 0) {
                        b84Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.a - j < 0) {
                    this.a = j;
                }
                b84Var.a(this);
                return 0;
            }
        }
    }

    @Override
    public final int compareTo(Object obj) {
        int i = ((this.a - ((a84) obj).a) > 0L ? 1 : ((this.a - ((a84) obj).a) == 0L ? 0 : -1));
        if (i > 0) {
            return 1;
        }
        if (i < 0) {
            return -1;
        }
        return 0;
    }

    public final void d(b84 b84Var) {
        if (this._heap != tod.a) {
            this._heap = b84Var;
        } else {
            gi6.j("Failed requirement.");
        }
    }

    @Override
    public final void dispose() {
        b84 b84Var;
        synchronized (this) {
            Object obj = this._heap;
            yk9 yk9Var = tod.a;
            if (obj == yk9Var) {
                return;
            }
            if (obj instanceof b84) {
                b84Var = (b84) obj;
            } else {
                b84Var = null;
            }
            if (b84Var != null) {
                b84Var.c(this);
            }
            this._heap = yk9Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}
