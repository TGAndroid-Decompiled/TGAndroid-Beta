package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;
public final class bg3 extends jcc {
    public final boolean J;
    public final boolean K;
    public final boolean L;
    public final boolean M;
    public final boolean N;
    public final boolean O;
    public final boolean P;
    public final SparseArray Q;
    public final SparseBooleanArray R;

    public bg3(cg3 cg3Var) {
        d(cg3Var);
        this.J = cg3Var.w0;
        this.K = cg3Var.x0;
        this.L = cg3Var.y0;
        this.M = cg3Var.z0;
        this.N = cg3Var.A0;
        this.O = cg3Var.B0;
        this.P = cg3Var.C0;
        SparseArray sparseArray = cg3Var.D0;
        SparseArray sparseArray2 = new SparseArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
        }
        this.Q = sparseArray2;
        this.R = cg3Var.E0.clone();
    }

    @Override
    public final void a(hcc hccVar) {
        this.H.put(hccVar.a, hccVar);
    }

    @Override
    public final kcc b() {
        return new cg3(this);
    }

    @Override
    public final jcc c() {
        super.c();
        return this;
    }

    public bg3() {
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
