package defpackage;

import android.util.SparseArray;
public final class m41 implements ha4 {
    public static final t21 s = new Object();
    public final fa4 a;
    public final int b;
    public final dr4 c;
    public final SparseArray d = new SparseArray();
    public boolean e;
    public aj2 f;
    public long h;
    public k4a n;
    public dr4[] r;

    public m41(fa4 fa4Var, int i, dr4 dr4Var) {
        this.a = fa4Var;
        this.b = i;
        this.c = dr4Var;
    }

    @Override
    public final void B() {
        SparseArray sparseArray = this.d;
        dr4[] dr4VarArr = new dr4[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            dr4 dr4Var = ((k41) sparseArray.valueAt(i)).d;
            dr4Var.getClass();
            dr4VarArr[i] = dr4Var;
        }
        this.r = dr4VarArr;
    }

    public final hj2 a() {
        k4a k4aVar = this.n;
        if (k4aVar instanceof hj2) {
            return (hj2) k4aVar;
        }
        if (k4aVar instanceof sp6) {
            return ((sp6) k4aVar).a;
        }
        return null;
    }

    public final void b(aj2 aj2Var, long j, long j2) {
        this.f = aj2Var;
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
                k41 k41Var = (k41) sparseArray.valueAt(i);
                if (aj2Var == null) {
                    k41Var.e = k41Var.c;
                } else {
                    k41Var.f = j2;
                    v7c R = aj2Var.R(k41Var.a);
                    k41Var.e = R;
                    dr4 dr4Var = k41Var.d;
                    if (dr4Var != null) {
                        R.g(dr4Var);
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
        dr4 dr4Var;
        SparseArray sparseArray = this.d;
        k41 k41Var = (k41) sparseArray.get(i);
        if (k41Var == null) {
            if (this.r == null) {
                z = true;
            } else {
                z = false;
            }
            w2f.p(z);
            if (i2 == this.b) {
                dr4Var = this.c;
            } else {
                dr4Var = null;
            }
            k41Var = new k41(i, i2, dr4Var);
            aj2 aj2Var = this.f;
            long j = this.h;
            if (aj2Var == null) {
                k41Var.e = k41Var.c;
            } else {
                k41Var.f = j;
                v7c R = aj2Var.R(i2);
                k41Var.e = R;
                dr4 dr4Var2 = k41Var.d;
                if (dr4Var2 != null) {
                    R.g(dr4Var2);
                }
            }
            sparseArray.put(i, k41Var);
        }
        return k41Var;
    }

    @Override
    public final void m0(k4a k4aVar) {
        this.n = k4aVar;
    }
}
