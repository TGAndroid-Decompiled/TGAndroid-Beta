package defpackage;

import android.util.SparseArray;
public final class o51 implements re4 {
    public static final w31 s = new Object();
    public final pe4 a;
    public final int b;
    public final ew4 c;
    public final SparseArray d = new SparseArray();
    public boolean e;
    public yk2 f;
    public long h;
    public sfa n;
    public ew4[] r;

    public o51(pe4 pe4Var, int i, ew4 ew4Var) {
        this.a = pe4Var;
        this.b = i;
        this.c = ew4Var;
    }

    @Override
    public final void E0() {
        SparseArray sparseArray = this.d;
        ew4[] ew4VarArr = new ew4[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            ew4 ew4Var = ((m51) sparseArray.valueAt(i)).d;
            ew4Var.getClass();
            ew4VarArr[i] = ew4Var;
        }
        this.r = ew4VarArr;
    }

    @Override
    public final rkc I1(int i, int i2) {
        boolean z;
        ew4 ew4Var;
        SparseArray sparseArray = this.d;
        m51 m51Var = (m51) sparseArray.get(i);
        if (m51Var == null) {
            if (this.r == null) {
                z = true;
            } else {
                z = false;
            }
            nif.q(z);
            if (i2 == this.b) {
                ew4Var = this.c;
            } else {
                ew4Var = null;
            }
            m51Var = new m51(i, i2, ew4Var);
            yk2 yk2Var = this.f;
            long j = this.h;
            if (yk2Var == null) {
                m51Var.e = m51Var.c;
            } else {
                m51Var.f = j;
                rkc d0 = yk2Var.d0(i2);
                m51Var.e = d0;
                ew4 ew4Var2 = m51Var.d;
                if (ew4Var2 != null) {
                    d0.g(ew4Var2);
                }
            }
            sparseArray.put(i, m51Var);
        }
        return m51Var;
    }

    @Override
    public final void S1(sfa sfaVar) {
        this.n = sfaVar;
    }

    public final fl2 a() {
        sfa sfaVar = this.n;
        if (sfaVar instanceof fl2) {
            return (fl2) sfaVar;
        }
        if (sfaVar instanceof jy6) {
            return ((jy6) sfaVar).a;
        }
        return null;
    }

    public final void b(yk2 yk2Var, long j, long j2) {
        this.f = yk2Var;
        this.h = j2;
        boolean z = this.e;
        pe4 pe4Var = this.a;
        if (!z) {
            pe4Var.f(this);
            if (j != -9223372036854775807L) {
                pe4Var.d(0L, j);
            }
            this.e = true;
            return;
        }
        if (j == -9223372036854775807L) {
            j = 0;
        }
        pe4Var.d(0L, j);
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.d;
            if (i < sparseArray.size()) {
                m51 m51Var = (m51) sparseArray.valueAt(i);
                if (yk2Var == null) {
                    m51Var.e = m51Var.c;
                } else {
                    m51Var.f = j2;
                    rkc d0 = yk2Var.d0(m51Var.a);
                    m51Var.e = d0;
                    ew4 ew4Var = m51Var.d;
                    if (ew4Var != null) {
                        d0.g(ew4Var);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }
}
