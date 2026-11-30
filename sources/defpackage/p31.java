package defpackage;

import android.util.SparseArray;
public final class p31 implements r84 {
    public static final w11 s = new Object();
    public final p84 a;
    public final int b;
    public final np4 c;
    public final SparseArray d = new SparseArray();
    public boolean e;
    public uh2 f;
    public long h;
    public r2a n;
    public np4[] r;

    public p31(p84 p84Var, int i, np4 np4Var) {
        this.a = p84Var;
        this.b = i;
        this.c = np4Var;
    }

    @Override
    public final void C() {
        SparseArray sparseArray = this.d;
        np4[] np4VarArr = new np4[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            np4 np4Var = ((n31) sparseArray.valueAt(i)).d;
            np4Var.getClass();
            np4VarArr[i] = np4Var;
        }
        this.r = np4VarArr;
    }

    public final bi2 a() {
        r2a r2aVar = this.n;
        if (r2aVar instanceof bi2) {
            return (bi2) r2aVar;
        }
        if (r2aVar instanceof bo6) {
            return ((bo6) r2aVar).a;
        }
        return null;
    }

    public final void b(uh2 uh2Var, long j, long j2) {
        this.f = uh2Var;
        this.h = j2;
        boolean z = this.e;
        p84 p84Var = this.a;
        if (!z) {
            p84Var.f(this);
            if (j != -9223372036854775807L) {
                p84Var.d(0L, j);
            }
            this.e = true;
            return;
        }
        if (j == -9223372036854775807L) {
            j = 0;
        }
        p84Var.d(0L, j);
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.d;
            if (i < sparseArray.size()) {
                n31 n31Var = (n31) sparseArray.valueAt(i);
                if (uh2Var == null) {
                    n31Var.e = n31Var.c;
                } else {
                    n31Var.f = j2;
                    v5c X = uh2Var.X(n31Var.a);
                    n31Var.e = X;
                    np4 np4Var = n31Var.d;
                    if (np4Var != null) {
                        X.g(np4Var);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final v5c e0(int i, int i2) {
        boolean z;
        np4 np4Var;
        SparseArray sparseArray = this.d;
        n31 n31Var = (n31) sparseArray.get(i);
        if (n31Var == null) {
            if (this.r == null) {
                z = true;
            } else {
                z = false;
            }
            u0f.p(z);
            if (i2 == this.b) {
                np4Var = this.c;
            } else {
                np4Var = null;
            }
            n31Var = new n31(i, i2, np4Var);
            uh2 uh2Var = this.f;
            long j = this.h;
            if (uh2Var == null) {
                n31Var.e = n31Var.c;
            } else {
                n31Var.f = j;
                v5c X = uh2Var.X(i2);
                n31Var.e = X;
                np4 np4Var2 = n31Var.d;
                if (np4Var2 != null) {
                    X.g(np4Var2);
                }
            }
            sparseArray.put(i, n31Var);
        }
        return n31Var;
    }

    @Override
    public final void m0(r2a r2aVar) {
        this.n = r2aVar;
    }
}
