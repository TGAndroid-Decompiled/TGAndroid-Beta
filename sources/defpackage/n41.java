package defpackage;

import android.util.SparseArray;
public final class n41 implements ha4 {
    public static final u21 s = new Object();
    public final fa4 a;
    public final int b;
    public final er4 c;
    public final SparseArray d = new SparseArray();
    public boolean e;
    public bj2 f;
    public long h;
    public k4a n;
    public er4[] r;

    public n41(fa4 fa4Var, int i, er4 er4Var) {
        this.a = fa4Var;
        this.b = i;
        this.c = er4Var;
    }

    @Override
    public final void B() {
        SparseArray sparseArray = this.d;
        er4[] er4VarArr = new er4[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            er4 er4Var = ((l41) sparseArray.valueAt(i)).d;
            er4Var.getClass();
            er4VarArr[i] = er4Var;
        }
        this.r = er4VarArr;
    }

    public final ij2 a() {
        k4a k4aVar = this.n;
        if (k4aVar instanceof ij2) {
            return (ij2) k4aVar;
        }
        if (k4aVar instanceof tp6) {
            return ((tp6) k4aVar).a;
        }
        return null;
    }

    public final void b(bj2 bj2Var, long j, long j2) {
        this.f = bj2Var;
        this.h = j2;
        boolean z = this.e;
        fa4 fa4Var = this.a;
        if (!z) {
            fa4Var.f(this);
            if (j != -9223372036854775807L) {
                fa4Var.d(0L, j);
            }
            this.e = true;
            return;
        }
        if (j == -9223372036854775807L) {
            j = 0;
        }
        fa4Var.d(0L, j);
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.d;
            if (i < sparseArray.size()) {
                l41 l41Var = (l41) sparseArray.valueAt(i);
                if (bj2Var == null) {
                    l41Var.e = l41Var.c;
                } else {
                    l41Var.f = j2;
                    v7c R = bj2Var.R(l41Var.a);
                    l41Var.e = R;
                    er4 er4Var = l41Var.d;
                    if (er4Var != null) {
                        R.g(er4Var);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final v7c e0(int i, int i2) {
        boolean z;
        er4 er4Var;
        SparseArray sparseArray = this.d;
        l41 l41Var = (l41) sparseArray.get(i);
        if (l41Var == null) {
            if (this.r == null) {
                z = true;
            } else {
                z = false;
            }
            v2f.p(z);
            if (i2 == this.b) {
                er4Var = this.c;
            } else {
                er4Var = null;
            }
            l41Var = new l41(i, i2, er4Var);
            bj2 bj2Var = this.f;
            long j = this.h;
            if (bj2Var == null) {
                l41Var.e = l41Var.c;
            } else {
                l41Var.f = j;
                v7c R = bj2Var.R(i2);
                l41Var.e = R;
                er4 er4Var2 = l41Var.d;
                if (er4Var2 != null) {
                    R.g(er4Var2);
                }
            }
            sparseArray.put(i, l41Var);
        }
        return l41Var;
    }

    @Override
    public final void m0(k4a k4aVar) {
        this.n = k4aVar;
    }
}
