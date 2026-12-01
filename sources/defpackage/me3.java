package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;
public final class me3 extends g7c {
    public final boolean J;
    public final boolean K;
    public final boolean L;
    public final boolean M;
    public final boolean N;
    public final boolean O;
    public final boolean P;
    public final SparseArray Q;
    public final SparseBooleanArray R;

    public me3(ne3 ne3Var) {
        d(ne3Var);
        this.J = ne3Var.w0;
        this.K = ne3Var.x0;
        this.L = ne3Var.y0;
        this.M = ne3Var.z0;
        this.N = ne3Var.A0;
        this.O = ne3Var.B0;
        this.P = ne3Var.C0;
        SparseArray sparseArray = ne3Var.D0;
        SparseArray sparseArray2 = new SparseArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
        }
        this.Q = sparseArray2;
        this.R = ne3Var.E0.clone();
    }

    @Override
    public final void a(e7c e7cVar) {
        this.H.put(e7cVar.a, e7cVar);
    }

    @Override
    public final h7c b() {
        return new ne3(this);
    }

    @Override
    public final g7c c() {
        super.c();
        return this;
    }

    public me3() {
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
