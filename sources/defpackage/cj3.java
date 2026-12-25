package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;
public final class cj3 extends plc {
    public final boolean J;
    public final boolean K;
    public final boolean L;
    public final boolean M;
    public boolean N;
    public final boolean O;
    public final boolean P;
    public final SparseArray Q;
    public final SparseBooleanArray R;

    public cj3(dj3 dj3Var) {
        d(dj3Var);
        this.J = dj3Var.w0;
        this.K = dj3Var.x0;
        this.L = dj3Var.y0;
        this.M = dj3Var.z0;
        this.N = dj3Var.A0;
        this.O = dj3Var.B0;
        this.P = dj3Var.C0;
        SparseArray sparseArray = dj3Var.D0;
        SparseArray sparseArray2 = new SparseArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
        }
        this.Q = sparseArray2;
        this.R = dj3Var.E0.clone();
    }

    @Override
    public final void a(nlc nlcVar) {
        this.H.put(nlcVar.a, nlcVar);
    }

    @Override
    public final qlc b() {
        return new dj3(this);
    }

    @Override
    public final plc c() {
        super.c();
        return this;
    }

    public cj3() {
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
