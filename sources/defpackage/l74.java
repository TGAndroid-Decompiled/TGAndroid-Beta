package defpackage;
public abstract class l74 implements Runnable, Comparable, or3 {
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public l74(long j) {
        this.a = j;
    }

    public final szb b() {
        Object obj = this._heap;
        if (obj instanceof szb) {
            return (szb) obj;
        }
        return null;
    }

    public final int c(long j, m74 m74Var, n74 n74Var) {
        l74 l74Var;
        boolean z;
        synchronized (this) {
            if (this._heap == ymd.a) {
                return 2;
            }
            synchronized (m74Var) {
                l74[] l74VarArr = m74Var.a;
                if (l74VarArr != null) {
                    l74Var = l74VarArr[0];
                } else {
                    l74Var = null;
                }
                int i = n74.s;
                if (cy.a.getIntVolatile(n74Var, n74.n) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return 1;
                }
                if (l74Var == null) {
                    m74Var.c = j;
                } else {
                    long j2 = l74Var.a;
                    if (j2 - j < 0) {
                        j = j2;
                    }
                    long j3 = m74Var.c;
                    if (j - j3 > 0) {
                        m74Var.c = j;
                    } else {
                        j = j3;
                    }
                }
                if (this.a - j < 0) {
                    this.a = j;
                }
                m74Var.a(this);
                return 0;
            }
        }
    }

    @Override
    public final int compareTo(Object obj) {
        int i = ((this.a - ((l74) obj).a) > 0L ? 1 : ((this.a - ((l74) obj).a) == 0L ? 0 : -1));
        if (i > 0) {
            return 1;
        }
        if (i < 0) {
            return -1;
        }
        return 0;
    }

    public final void d(m74 m74Var) {
        if (this._heap != ymd.a) {
            this._heap = m74Var;
        } else {
            jh6.j("Failed requirement.");
        }
    }

    @Override
    public final void dispose() {
        m74 m74Var;
        synchronized (this) {
            Object obj = this._heap;
            sv2 sv2Var = ymd.a;
            if (obj == sv2Var) {
                return;
            }
            if (obj instanceof m74) {
                m74Var = (m74) obj;
            } else {
                m74Var = null;
            }
            if (m74Var != null) {
                m74Var.c(this);
            }
            this._heap = sv2Var;
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.a + ']';
    }
}
