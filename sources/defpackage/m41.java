package defpackage;

import android.util.SparseArray;
public final class m41 implements ga4 {
    public static final t21 s = new Object();
    public final ea4 a;
    public final int b;
    public final cr4 c;
    public final SparseArray d = new SparseArray();
    public boolean e;
    public aj2 f;
    public long h;
    public j4a n;
    public cr4[] r;

    public m41(ea4 ea4Var, int i, cr4 cr4Var) {
        this.a = ea4Var;
        this.b = i;
        this.c = cr4Var;
    }

    @Override
    public final void B() {
        SparseArray sparseArray = this.d;
        cr4[] cr4VarArr = new cr4[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            cr4 cr4Var = ((k41) sparseArray.valueAt(i)).d;
            cr4Var.getClass();
            cr4VarArr[i] = cr4Var;
        }
        this.r = cr4VarArr;
    }

    public final hj2 a() {
        j4a j4aVar = this.n;
        if (j4aVar instanceof hj2) {
            return (hj2) j4aVar;
        }
        if (j4aVar instanceof rp6) {
            return ((rp6) j4aVar).a;
        }
        return null;
    }

    public final void b(aj2 aj2Var, long j, long j2) {
        this.f = aj2Var;
        this.h = j2;
        boolean z = this.e;
        ea4 ea4Var = this.a;
        if (!z) {
            ea4Var.f(this);
            if (j != -9223372036854775807L) {
                ea4Var.d(0L, j);
            }
            this.e = true;
            return;
        }
        if (j == -9223372036854775807L) {
            j = 0;
        }
        ea4Var.d(0L, j);
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.d;
            if (i < sparseArray.size()) {
                k41 k41Var = (k41) sparseArray.valueAt(i);
                if (aj2Var == null) {
                    k41Var.e = k41Var.c;
                } else {
                    k41Var.f = j2;
                    u7c R = aj2Var.R(k41Var.a);
                    k41Var.e = R;
                    cr4 cr4Var = k41Var.d;
                    if (cr4Var != null) {
                        R.g(cr4Var);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final u7c e0(int i, int i2) {
        boolean z;
        cr4 cr4Var;
        SparseArray sparseArray = this.d;
        k41 k41Var = (k41) sparseArray.get(i);
        if (k41Var == null) {
            if (this.r == null) {
                z = true;
            } else {
                z = false;
            }
            v2f.p(z);
            if (i2 == this.b) {
                cr4Var = this.c;
            } else {
                cr4Var = null;
            }
            k41Var = new k41(i, i2, cr4Var);
            aj2 aj2Var = this.f;
            long j = this.h;
            if (aj2Var == null) {
                k41Var.e = k41Var.c;
            } else {
                k41Var.f = j;
                u7c R = aj2Var.R(i2);
                k41Var.e = R;
                cr4 cr4Var2 = k41Var.d;
                if (cr4Var2 != null) {
                    R.g(cr4Var2);
                }
            }
            sparseArray.put(i, k41Var);
        }
        return k41Var;
    }

    @Override
    public final void m0(j4a j4aVar) {
        this.n = j4aVar;
    }
}
