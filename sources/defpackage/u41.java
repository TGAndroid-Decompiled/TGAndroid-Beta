package defpackage;

import android.util.SparseArray;
public final class u41 implements bb4 {
    public static final b31 s = new Object();
    public final za4 a;
    public final int b;
    public final is4 c;
    public final SparseArray d = new SparseArray();
    public boolean e;
    public vj2 f;
    public long h;
    public v9a n;
    public is4[] r;

    public u41(za4 za4Var, int i, is4 is4Var) {
        this.a = za4Var;
        this.b = i;
        this.c = is4Var;
    }

    public final ck2 a() {
        v9a v9aVar = this.n;
        if (v9aVar instanceof ck2) {
            return (ck2) v9aVar;
        }
        if (v9aVar instanceof rt6) {
            return ((rt6) v9aVar).a;
        }
        return null;
    }

    public final void b(vj2 vj2Var, long j, long j2) {
        this.f = vj2Var;
        this.h = j2;
        boolean z = this.e;
        za4 za4Var = this.a;
        if (!z) {
            za4Var.f(this);
            if (j != -9223372036854775807L) {
                za4Var.d(0L, j);
            }
            this.e = true;
            return;
        }
        if (j == -9223372036854775807L) {
            j = 0;
        }
        za4Var.d(0L, j);
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.d;
            if (i < sparseArray.size()) {
                s41 s41Var = (s41) sparseArray.valueAt(i);
                if (vj2Var == null) {
                    s41Var.e = s41Var.c;
                } else {
                    s41Var.f = j2;
                    wec c0 = vj2Var.c0(s41Var.a);
                    s41Var.e = c0;
                    is4 is4Var = s41Var.d;
                    if (is4Var != null) {
                        c0.g(is4Var);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final void j0() {
        SparseArray sparseArray = this.d;
        is4[] is4VarArr = new is4[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            is4 is4Var = ((s41) sparseArray.valueAt(i)).d;
            is4Var.getClass();
            is4VarArr[i] = is4Var;
        }
        this.r = is4VarArr;
    }

    @Override
    public final wec r0(int i, int i2) {
        boolean z;
        is4 is4Var;
        SparseArray sparseArray = this.d;
        s41 s41Var = (s41) sparseArray.get(i);
        if (s41Var == null) {
            if (this.r == null) {
                z = true;
            } else {
                z = false;
            }
            vaf.p(z);
            if (i2 == this.b) {
                is4Var = this.c;
            } else {
                is4Var = null;
            }
            s41Var = new s41(i, i2, is4Var);
            vj2 vj2Var = this.f;
            long j = this.h;
            if (vj2Var == null) {
                s41Var.e = s41Var.c;
            } else {
                s41Var.f = j;
                wec c0 = vj2Var.c0(i2);
                s41Var.e = c0;
                is4 is4Var2 = s41Var.d;
                if (is4Var2 != null) {
                    c0.g(is4Var2);
                }
            }
            sparseArray.put(i, s41Var);
        }
        return s41Var;
    }

    @Override
    public final void u0(v9a v9aVar) {
        this.n = v9aVar;
    }
}
