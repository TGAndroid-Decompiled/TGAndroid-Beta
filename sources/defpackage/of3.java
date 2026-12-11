package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;
public final class of3 extends hac {
    public final boolean J;
    public final boolean K;
    public final boolean L;
    public final boolean M;
    public final boolean N;
    public final boolean O;
    public final boolean P;
    public final SparseArray Q;
    public final SparseBooleanArray R;

    public of3(pf3 pf3Var) {
        d(pf3Var);
        this.J = pf3Var.w0;
        this.K = pf3Var.x0;
        this.L = pf3Var.y0;
        this.M = pf3Var.z0;
        this.N = pf3Var.A0;
        this.O = pf3Var.B0;
        this.P = pf3Var.C0;
        SparseArray sparseArray = pf3Var.D0;
        SparseArray sparseArray2 = new SparseArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
        }
        this.Q = sparseArray2;
        this.R = pf3Var.E0.clone();
    }

    @Override
    public final void a(fac facVar) {
        this.H.put(facVar.a, facVar);
    }

    @Override
    public final iac b() {
        return new pf3(this);
    }

    @Override
    public final hac c() {
        super.c();
        return this;
    }

    public of3() {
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
