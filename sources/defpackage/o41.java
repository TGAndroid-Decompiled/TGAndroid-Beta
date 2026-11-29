package defpackage;

import android.util.SparseArray;
public final class o41 implements j94 {
    public static final v21 s = new Object();
    public final h94 a;
    public final int b;
    public final np4 c;
    public final SparseArray d = new SparseArray();
    public boolean e;
    public nz6 f;
    public long h;
    public s1a n;
    public np4[] r;

    public o41(h94 h94Var, int i, np4 np4Var) {
        this.a = h94Var;
        this.b = i;
        this.c = np4Var;
    }

    @Override
    public final void B() {
        SparseArray sparseArray = this.d;
        np4[] np4VarArr = new np4[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            np4 np4Var = ((m41) sparseArray.valueAt(i)).d;
            np4Var.getClass();
            np4VarArr[i] = np4Var;
        }
        this.r = np4VarArr;
    }

    public final zi2 a() {
        s1a s1aVar = this.n;
        if (s1aVar instanceof zi2) {
            return (zi2) s1aVar;
        }
        if (s1aVar instanceof sn6) {
            return ((sn6) s1aVar).a;
        }
        return null;
    }

    public final void b(nz6 nz6Var, long j, long j2) {
        this.f = nz6Var;
        this.h = j2;
        boolean z = this.e;
        h94 h94Var = this.a;
        if (!z) {
            h94Var.f(this);
            if (j != -9223372036854775807L) {
                h94Var.d(0L, j);
            }
            this.e = true;
            return;
        }
        if (j == -9223372036854775807L) {
            j = 0;
        }
        h94Var.d(0L, j);
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.d;
            if (i < sparseArray.size()) {
                m41 m41Var = (m41) sparseArray.valueAt(i);
                if (nz6Var == null) {
                    m41Var.e = m41Var.c;
                } else {
                    m41Var.f = j2;
                    y4c Q = nz6Var.Q(m41Var.a);
                    m41Var.e = Q;
                    np4 np4Var = m41Var.d;
                    if (np4Var != null) {
                        Q.g(np4Var);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final y4c e0(int i, int i2) {
        boolean z;
        np4 np4Var;
        SparseArray sparseArray = this.d;
        m41 m41Var = (m41) sparseArray.get(i);
        if (m41Var == null) {
            if (this.r == null) {
                z = true;
            } else {
                z = false;
            }
            kze.p(z);
            if (i2 == this.b) {
                np4Var = this.c;
            } else {
                np4Var = null;
            }
            m41Var = new m41(i, i2, np4Var);
            nz6 nz6Var = this.f;
            long j = this.h;
            if (nz6Var == null) {
                m41Var.e = m41Var.c;
            } else {
                m41Var.f = j;
                y4c Q = nz6Var.Q(i2);
                m41Var.e = Q;
                np4 np4Var2 = m41Var.d;
                if (np4Var2 != null) {
                    Q.g(np4Var2);
                }
            }
            sparseArray.put(i, m41Var);
        }
        return m41Var;
    }

    @Override
    public final void m0(s1a s1aVar) {
        this.n = s1aVar;
    }
}
