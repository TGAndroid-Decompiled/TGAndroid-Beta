package defpackage;

import android.util.SparseArray;
public final class u41 implements y94 {
    public static final d31 s = new Object();
    public final w94 a;
    public final int b;
    public final qq4 c;
    public final SparseArray d = new SparseArray();
    public boolean e;
    public e17 f;
    public long h;
    public a3a n;
    public qq4[] r;

    public u41(w94 w94Var, int i, qq4 qq4Var) {
        this.a = w94Var;
        this.b = i;
        this.c = qq4Var;
    }

    @Override
    public final m8f D1(int i, int i2) {
        boolean z;
        qq4 qq4Var;
        SparseArray sparseArray = this.d;
        s41 s41Var = (s41) sparseArray.get(i);
        if (s41Var == null) {
            if (this.r == null) {
                z = true;
            } else {
                z = false;
            }
            a7i.q(z);
            if (i2 == this.b) {
                qq4Var = this.c;
            } else {
                qq4Var = null;
            }
            s41Var = new s41(i, i2, qq4Var);
            e17 e17Var = this.f;
            long j = this.h;
            if (e17Var == null) {
                s41Var.e = s41Var.c;
            } else {
                s41Var.f = j;
                m8f F = e17Var.F(i2);
                s41Var.e = F;
                qq4 qq4Var2 = s41Var.d;
                if (qq4Var2 != null) {
                    F.g(qq4Var2);
                }
            }
            sparseArray.put(i, s41Var);
        }
        return s41Var;
    }

    @Override
    public final void O0() {
        SparseArray sparseArray = this.d;
        qq4[] qq4VarArr = new qq4[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            qq4 qq4Var = ((s41) sparseArray.valueAt(i)).d;
            qq4Var.getClass();
            qq4VarArr[i] = qq4Var;
        }
        this.r = qq4VarArr;
    }

    @Override
    public final void S1(a3a a3aVar) {
        this.n = a3aVar;
    }

    public final bi2 a() {
        a3a a3aVar = this.n;
        if (a3aVar instanceof bi2) {
            return (bi2) a3aVar;
        }
        if (a3aVar instanceof aq6) {
            return ((aq6) a3aVar).a;
        }
        return null;
    }

    public final void b(e17 e17Var, long j, long j2) {
        this.f = e17Var;
        this.h = j2;
        boolean z = this.e;
        w94 w94Var = this.a;
        if (!z) {
            w94Var.f(this);
            if (j != -9223372036854775807L) {
                w94Var.d(0L, j);
            }
            this.e = true;
            return;
        }
        if (j == -9223372036854775807L) {
            j = 0;
        }
        w94Var.d(0L, j);
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.d;
            if (i < sparseArray.size()) {
                s41 s41Var = (s41) sparseArray.valueAt(i);
                if (e17Var == null) {
                    s41Var.e = s41Var.c;
                } else {
                    s41Var.f = j2;
                    m8f F = e17Var.F(s41Var.a);
                    s41Var.e = F;
                    qq4 qq4Var = s41Var.d;
                    if (qq4Var != null) {
                        F.g(qq4Var);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }
}
