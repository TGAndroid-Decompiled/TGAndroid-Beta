package defpackage;

import android.util.SparseArray;
public final class i61 implements of4 {
    public static final q41 s = new Object();
    public final mf4 a;
    public final int b;
    public final cx4 c;
    public final SparseArray d = new SparseArray();
    public boolean e;
    public sa7 f;
    public long h;
    public aha n;
    public cx4[] r;

    public i61(mf4 mf4Var, int i, cx4 cx4Var) {
        this.a = mf4Var;
        this.b = i;
        this.c = cx4Var;
    }

    @Override
    public final z5e E0(int i, int i2) {
        boolean z;
        cx4 cx4Var;
        SparseArray sparseArray = this.d;
        g61 g61Var = (g61) sparseArray.get(i);
        if (g61Var == null) {
            if (this.r == null) {
                z = true;
            } else {
                z = false;
            }
            i4h.q(z);
            if (i2 == this.b) {
                cx4Var = this.c;
            } else {
                cx4Var = null;
            }
            g61Var = new g61(i, i2, cx4Var);
            sa7 sa7Var = this.f;
            long j = this.h;
            if (sa7Var == null) {
                g61Var.e = g61Var.c;
            } else {
                g61Var.f = j;
                z5e K = sa7Var.K(i2);
                g61Var.e = K;
                cx4 cx4Var2 = g61Var.d;
                if (cx4Var2 != null) {
                    K.g(cx4Var2);
                }
            }
            sparseArray.put(i, g61Var);
        }
        return g61Var;
    }

    @Override
    public final void F0(aha ahaVar) {
        this.n = ahaVar;
    }

    @Override
    public final void S() {
        SparseArray sparseArray = this.d;
        cx4[] cx4VarArr = new cx4[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            cx4 cx4Var = ((g61) sparseArray.valueAt(i)).d;
            cx4Var.getClass();
            cx4VarArr[i] = cx4Var;
        }
        this.r = cx4VarArr;
    }

    public final zl2 a() {
        aha ahaVar = this.n;
        if (ahaVar instanceof zl2) {
            return (zl2) ahaVar;
        }
        if (ahaVar instanceof mz6) {
            return ((mz6) ahaVar).a;
        }
        return null;
    }

    public final void b(sa7 sa7Var, long j, long j2) {
        this.f = sa7Var;
        this.h = j2;
        boolean z = this.e;
        mf4 mf4Var = this.a;
        if (!z) {
            mf4Var.f(this);
            if (j != -9223372036854775807L) {
                mf4Var.d(0L, j);
            }
            this.e = true;
            return;
        }
        if (j == -9223372036854775807L) {
            j = 0;
        }
        mf4Var.d(0L, j);
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.d;
            if (i < sparseArray.size()) {
                g61 g61Var = (g61) sparseArray.valueAt(i);
                if (sa7Var == null) {
                    g61Var.e = g61Var.c;
                } else {
                    g61Var.f = j2;
                    z5e K = sa7Var.K(g61Var.a);
                    g61Var.e = K;
                    cx4 cx4Var = g61Var.d;
                    if (cx4Var != null) {
                        K.g(cx4Var);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }
}
