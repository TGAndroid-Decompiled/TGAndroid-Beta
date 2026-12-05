package defpackage;

import android.util.SparseArray;
public final class n41 implements ga4 {
    public static final u21 s = new Object();
    public final ea4 a;
    public final int b;
    public final mr4 c;
    public final SparseArray d = new SparseArray();
    public boolean e;
    public aj2 f;
    public long h;
    public s5a n;
    public mr4[] r;

    public n41(ea4 ea4Var, int i, mr4 mr4Var) {
        this.a = ea4Var;
        this.b = i;
        this.c = mr4Var;
    }

    @Override
    public final void B() {
        SparseArray sparseArray = this.d;
        mr4[] mr4VarArr = new mr4[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            mr4 mr4Var = ((l41) sparseArray.valueAt(i)).d;
            mr4Var.getClass();
            mr4VarArr[i] = mr4Var;
        }
        this.r = mr4VarArr;
    }

    public final hj2 a() {
        s5a s5aVar = this.n;
        if (s5aVar instanceof hj2) {
            return (hj2) s5aVar;
        }
        if (s5aVar instanceof dq6) {
            return ((dq6) s5aVar).a;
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
                l41 l41Var = (l41) sparseArray.valueAt(i);
                if (aj2Var == null) {
                    l41Var.e = l41Var.c;
                } else {
                    l41Var.f = j2;
                    j9c R = aj2Var.R(l41Var.a);
                    l41Var.e = R;
                    mr4 mr4Var = l41Var.d;
                    if (mr4Var != null) {
                        R.g(mr4Var);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final j9c e0(int i, int i2) {
        boolean z;
        mr4 mr4Var;
        SparseArray sparseArray = this.d;
        l41 l41Var = (l41) sparseArray.get(i);
        if (l41Var == null) {
            if (this.r == null) {
                z = true;
            } else {
                z = false;
            }
            q4f.p(z);
            if (i2 == this.b) {
                mr4Var = this.c;
            } else {
                mr4Var = null;
            }
            l41Var = new l41(i, i2, mr4Var);
            aj2 aj2Var = this.f;
            long j = this.h;
            if (aj2Var == null) {
                l41Var.e = l41Var.c;
            } else {
                l41Var.f = j;
                j9c R = aj2Var.R(i2);
                l41Var.e = R;
                mr4 mr4Var2 = l41Var.d;
                if (mr4Var2 != null) {
                    R.g(mr4Var2);
                }
            }
            sparseArray.put(i, l41Var);
        }
        return l41Var;
    }

    @Override
    public final void m0(s5a s5aVar) {
        this.n = s5aVar;
    }
}
