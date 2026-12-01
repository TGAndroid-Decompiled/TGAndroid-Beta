package defpackage;

import android.util.SparseArray;
public final class a41 implements n94 {
    public static final h21 s = new Object();
    public final l94 a;
    public final int b;
    public final kq4 c;
    public final SparseArray d = new SparseArray();
    public boolean e;
    public ni2 f;
    public long h;
    public t3a n;
    public kq4[] r;

    public a41(l94 l94Var, int i, kq4 kq4Var) {
        this.a = l94Var;
        this.b = i;
        this.c = kq4Var;
    }

    @Override
    public final void B() {
        SparseArray sparseArray = this.d;
        kq4[] kq4VarArr = new kq4[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            kq4 kq4Var = ((y31) sparseArray.valueAt(i)).d;
            kq4Var.getClass();
            kq4VarArr[i] = kq4Var;
        }
        this.r = kq4VarArr;
    }

    public final ui2 a() {
        t3a t3aVar = this.n;
        if (t3aVar instanceof ui2) {
            return (ui2) t3aVar;
        }
        if (t3aVar instanceof zo6) {
            return ((zo6) t3aVar).a;
        }
        return null;
    }

    public final void b(ni2 ni2Var, long j, long j2) {
        this.f = ni2Var;
        this.h = j2;
        boolean z = this.e;
        l94 l94Var = this.a;
        if (!z) {
            l94Var.f(this);
            if (j != -9223372036854775807L) {
                l94Var.d(0L, j);
            }
            this.e = true;
            return;
        }
        if (j == -9223372036854775807L) {
            j = 0;
        }
        l94Var.d(0L, j);
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.d;
            if (i < sparseArray.size()) {
                y31 y31Var = (y31) sparseArray.valueAt(i);
                if (ni2Var == null) {
                    y31Var.e = y31Var.c;
                } else {
                    y31Var.f = j2;
                    a7c R = ni2Var.R(y31Var.a);
                    y31Var.e = R;
                    kq4 kq4Var = y31Var.d;
                    if (kq4Var != null) {
                        R.g(kq4Var);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final a7c c0(int i, int i2) {
        boolean z;
        kq4 kq4Var;
        SparseArray sparseArray = this.d;
        y31 y31Var = (y31) sparseArray.get(i);
        if (y31Var == null) {
            if (this.r == null) {
                z = true;
            } else {
                z = false;
            }
            x1f.p(z);
            if (i2 == this.b) {
                kq4Var = this.c;
            } else {
                kq4Var = null;
            }
            y31Var = new y31(i, i2, kq4Var);
            ni2 ni2Var = this.f;
            long j = this.h;
            if (ni2Var == null) {
                y31Var.e = y31Var.c;
            } else {
                y31Var.f = j;
                a7c R = ni2Var.R(i2);
                y31Var.e = R;
                kq4 kq4Var2 = y31Var.d;
                if (kq4Var2 != null) {
                    R.g(kq4Var2);
                }
            }
            sparseArray.put(i, y31Var);
        }
        return y31Var;
    }

    @Override
    public final void f0(t3a t3aVar) {
        this.n = t3aVar;
    }
}
