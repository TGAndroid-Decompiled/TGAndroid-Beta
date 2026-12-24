package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;
public final class ej3 extends zmc {
    public final boolean J;
    public final boolean K;
    public final boolean L;
    public final boolean M;
    public boolean N;
    public final boolean O;
    public final boolean P;
    public final SparseArray Q;
    public final SparseBooleanArray R;

    public ej3(fj3 fj3Var) {
        d(fj3Var);
        this.J = fj3Var.w0;
        this.K = fj3Var.x0;
        this.L = fj3Var.y0;
        this.M = fj3Var.z0;
        this.N = fj3Var.A0;
        this.O = fj3Var.B0;
        this.P = fj3Var.C0;
        SparseArray sparseArray = fj3Var.D0;
        SparseArray sparseArray2 = new SparseArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
        }
        this.Q = sparseArray2;
        this.R = fj3Var.E0.clone();
    }

    @Override
    public final void a(xmc xmcVar) {
        this.H.put(xmcVar.a, xmcVar);
    }

    @Override
    public final anc b() {
        return new fj3(this);
    }

    @Override
    public final zmc c() {
        super.c();
        return this;
    }

    public ej3() {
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
