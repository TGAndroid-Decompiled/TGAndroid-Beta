package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;
public final class pf3 extends nac {
    public final boolean J;
    public final boolean K;
    public final boolean L;
    public final boolean M;
    public final boolean N;
    public final boolean O;
    public final boolean P;
    public final SparseArray Q;
    public final SparseBooleanArray R;

    public pf3(qf3 qf3Var) {
        d(qf3Var);
        this.J = qf3Var.w0;
        this.K = qf3Var.x0;
        this.L = qf3Var.y0;
        this.M = qf3Var.z0;
        this.N = qf3Var.A0;
        this.O = qf3Var.B0;
        this.P = qf3Var.C0;
        SparseArray sparseArray = qf3Var.D0;
        SparseArray sparseArray2 = new SparseArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
        }
        this.Q = sparseArray2;
        this.R = qf3Var.E0.clone();
    }

    @Override
    public final void a(lac lacVar) {
        this.H.put(lacVar.a, lacVar);
    }

    @Override
    public final oac b() {
        return new qf3(this);
    }

    @Override
    public final nac c() {
        super.c();
        return this;
    }

    public pf3() {
        this.Q = new SparseArray();
        this.R = new SparseBooleanArray();
        this.J = true;
        this.K = true;
        this.L = true;
        this.M = true;
        this.N = true;
        this.O = true;
        this.P = true;
    }
}
