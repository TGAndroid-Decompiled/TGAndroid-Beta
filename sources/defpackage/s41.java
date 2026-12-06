package defpackage;

import android.util.SparseArray;
public final class s41 implements ka4 {
    public static final z21 s = new Object();
    public final ia4 a;
    public final int b;
    public final or4 c;
    public final SparseArray d = new SparseArray();
    public boolean e;
    public fj2 f;
    public long h;
    public c6a n;
    public or4[] r;

    public s41(ia4 ia4Var, int i, or4 or4Var) {
        this.a = ia4Var;
        this.b = i;
        this.c = or4Var;
    }

    @Override
    public final void B() {
        SparseArray sparseArray = this.d;
        or4[] or4VarArr = new or4[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            or4 or4Var = ((q41) sparseArray.valueAt(i)).d;
            or4Var.getClass();
            or4VarArr[i] = or4Var;
        }
        this.r = or4VarArr;
    }

    public final mj2 a() {
        c6a c6aVar = this.n;
        if (c6aVar instanceof mj2) {
            return (mj2) c6aVar;
        }
        if (c6aVar instanceof jq6) {
            return ((jq6) c6aVar).a;
        }
        return null;
    }

    @Override
    public final p9c a0(int i, int i2) {
        boolean z;
        or4 or4Var;
        SparseArray sparseArray = this.d;
        q41 q41Var = (q41) sparseArray.get(i);
        if (q41Var == null) {
            if (this.r == null) {
                z = true;
            } else {
                z = false;
            }
            u4f.p(z);
            if (i2 == this.b) {
                or4Var = this.c;
            } else {
                or4Var = null;
            }
            q41Var = new q41(i, i2, or4Var);
            fj2 fj2Var = this.f;
            long j = this.h;
            if (fj2Var == null) {
                q41Var.e = q41Var.c;
            } else {
                q41Var.f = j;
                p9c P = fj2Var.P(i2);
                q41Var.e = P;
                or4 or4Var2 = q41Var.d;
                if (or4Var2 != null) {
                    P.g(or4Var2);
                }
            }
            sparseArray.put(i, q41Var);
        }
        return q41Var;
    }

    public final void b(fj2 fj2Var, long j, long j2) {
        this.f = fj2Var;
        this.h = j2;
        boolean z = this.e;
        ia4 ia4Var = this.a;
        if (!z) {
            ia4Var.f(this);
            if (j != -9223372036854775807L) {
                ia4Var.d(0L, j);
            }
            this.e = true;
            return;
        }
        if (j == -9223372036854775807L) {
            j = 0;
        }
        ia4Var.d(0L, j);
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.d;
            if (i < sparseArray.size()) {
                q41 q41Var = (q41) sparseArray.valueAt(i);
                if (fj2Var == null) {
                    q41Var.e = q41Var.c;
                } else {
                    q41Var.f = j2;
                    p9c P = fj2Var.P(q41Var.a);
                    q41Var.e = P;
                    or4 or4Var = q41Var.d;
                    if (or4Var != null) {
                        P.g(or4Var);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void l0(c6a c6aVar) {
        this.n = c6aVar;
    }
}
