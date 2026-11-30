package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;
public final class od3 extends s4c {
    public final boolean J;
    public final boolean K;
    public final boolean L;
    public final boolean M;
    public final boolean N;
    public final boolean O;
    public final boolean P;
    public final SparseArray Q;
    public final SparseBooleanArray R;

    public od3(pd3 pd3Var) {
        d(pd3Var);
        this.J = pd3Var.w0;
        this.K = pd3Var.x0;
        this.L = pd3Var.y0;
        this.M = pd3Var.z0;
        this.N = pd3Var.A0;
        this.O = pd3Var.B0;
        this.P = pd3Var.C0;
        SparseArray sparseArray = pd3Var.D0;
        SparseArray sparseArray2 = new SparseArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
        }
        this.Q = sparseArray2;
        this.R = pd3Var.E0.clone();
    }

    @Override
    public final void a(q4c q4cVar) {
        this.H.put(q4cVar.a, q4cVar);
    }

    @Override
    public final t4c b() {
        return new pd3(this);
    }

    @Override
    public final s4c c() {
        super.c();
        return this;
    }

    public od3() {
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
