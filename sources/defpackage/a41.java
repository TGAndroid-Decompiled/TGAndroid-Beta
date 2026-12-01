package defpackage;

import android.util.SparseArray;
public final class a41 implements m94 {
    public static final h21 s = new Object();
    public final k94 a;
    public final int b;
    public final jq4 c;
    public final SparseArray d = new SparseArray();
    public boolean e;
    public ni2 f;
    public long h;
    public q3a n;
    public jq4[] r;

    public a41(k94 k94Var, int i, jq4 jq4Var) {
        this.a = k94Var;
        this.b = i;
        this.c = jq4Var;
    }

    @Override
    public final void B() {
        SparseArray sparseArray = this.d;
        jq4[] jq4VarArr = new jq4[sparseArray.size()];
        for (int i = 0; i < sparseArray.size(); i++) {
            jq4 jq4Var = ((y31) sparseArray.valueAt(i)).d;
            jq4Var.getClass();
            jq4VarArr[i] = jq4Var;
        }
        this.r = jq4VarArr;
    }

    public final ui2 a() {
        q3a q3aVar = this.n;
        if (q3aVar instanceof ui2) {
            return (ui2) q3aVar;
        }
        if (q3aVar instanceof yo6) {
            return ((yo6) q3aVar).a;
        }
        return null;
    }

    public final void b(ni2 ni2Var, long j, long j2) {
        this.f = ni2Var;
        this.h = j2;
        boolean z = this.e;
        k94 k94Var = this.a;
        if (!z) {
            k94Var.f(this);
            if (j != -9223372036854775807L) {
                k94Var.d(0L, j);
            }
            this.e = true;
            return;
        }
        if (j == -9223372036854775807L) {
            j = 0;
        }
        k94Var.d(0L, j);
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.d;
            if (i < sparseArray.size()) {
                y31 y31Var = (y31) sparseArray.valueAt(i);
                if (ni2Var == null) {
                    y31Var.e = y31Var.c;
                } else {
                    y31Var.f = j2;
                    x6c R = ni2Var.R(y31Var.a);
                    y31Var.e = R;
                    jq4 jq4Var = y31Var.d;
                    if (jq4Var != null) {
                        R.g(jq4Var);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override
    public final x6c c0(int i, int i2) {
        boolean z;
        jq4 jq4Var;
        SparseArray sparseArray = this.d;
        y31 y31Var = (y31) sparseArray.get(i);
        if (y31Var == null) {
            if (this.r == null) {
                z = true;
            } else {
                z = false;
            }
            u1f.p(z);
            if (i2 == this.b) {
                jq4Var = this.c;
            } else {
                jq4Var = null;
            }
            y31Var = new y31(i, i2, jq4Var);
            ni2 ni2Var = this.f;
            long j = this.h;
            if (ni2Var == null) {
                y31Var.e = y31Var.c;
            } else {
                y31Var.f = j;
                x6c R = ni2Var.R(i2);
                y31Var.e = R;
                jq4 jq4Var2 = y31Var.d;
                if (jq4Var2 != null) {
                    R.g(jq4Var2);
                }
            }
            sparseArray.put(i, y31Var);
        }
        return y31Var;
    }

    @Override
    public final void f0(q3a q3aVar) {
        this.n = q3aVar;
    }
}
