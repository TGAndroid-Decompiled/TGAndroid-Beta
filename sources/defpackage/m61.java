package defpackage;

import android.util.SparseArray;
public final class m61 implements tf4 {
    public static final u41 s = new Object();
    public final rf4 a;
    public final int b;
    public final gx4 c;
    public final SparseArray d = new SparseArray();
    public boolean e;
    public la7 f;
    public long h;
    public iga n;
    public gx4[] r;

    public m61(rf4 rf4Var, int i, gx4 gx4Var) {
        this.a = rf4Var;
        this.b = i;
        this.c = gx4Var;
    }

    @Override
    public final void Z() {
        SparseArray sparseArray = this.d;
        gx4[] gx4VarArr = new gx4[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            gx4 gx4Var = ((k61) sparseArray.valueAt(i)).d;
            gx4Var.getClass();
            gx4VarArr[i] = gx4Var;
        }
        this.r = gx4VarArr;
    }

    public final gm2 a() {
        iga igaVar = this.n;
        if (igaVar instanceof gm2) {
            return (gm2) igaVar;
        }
        if (igaVar instanceof fz6) {
            return ((fz6) igaVar).a;
        }
        return null;
    }

    public final void b(la7 la7Var, long j, long j2) {
        this.f = la7Var;
        this.h = j2;
        boolean z = this.e;
        rf4 rf4Var = this.a;
        if (!z) {
            rf4Var.f(this);
            if (j != -9223372036854775807L) {
                rf4Var.d(0L, j);
            }
            this.e = true;
            return;
        }
        if (j == -9223372036854775807L) {
            j = 0;
        }
        rf4Var.d(0L, j);
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.d;
            if (i < sparseArray.size()) {
                k61 k61Var = (k61) sparseArray.valueAt(i);
                if (la7Var == null) {
                    k61Var.e = k61Var.c;
                } else {
                    k61Var.f = j2;
                    llc R = la7Var.R(k61Var.a);
                    k61Var.e = R;
                    gx4 gx4Var = k61Var.d;
                    if (gx4Var != null) {
                        R.g(gx4Var);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final llc m1(int i, int i2) {
        boolean z;
        gx4 gx4Var;
        SparseArray sparseArray = this.d;
        k61 k61Var = (k61) sparseArray.get(i);
        if (k61Var == null) {
            if (this.r == null) {
                z = true;
            } else {
                z = false;
            }
            tjf.q(z);
            if (i2 == this.b) {
                gx4Var = this.c;
            } else {
                gx4Var = null;
            }
            k61Var = new k61(i, i2, gx4Var);
            la7 la7Var = this.f;
            long j = this.h;
            if (la7Var == null) {
                k61Var.e = k61Var.c;
            } else {
                k61Var.f = j;
                llc R = la7Var.R(i2);
                k61Var.e = R;
                gx4 gx4Var2 = k61Var.d;
                if (gx4Var2 != null) {
                    R.g(gx4Var2);
                }
            }
            sparseArray.put(i, k61Var);
        }
        return k61Var;
    }

    @Override
    public final void z1(iga igaVar) {
        this.n = igaVar;
    }
}
