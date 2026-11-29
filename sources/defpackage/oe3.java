package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;
public final class oe3 extends c5c {
    public final boolean J;
    public final boolean K;
    public final boolean L;
    public final boolean M;
    public final boolean N;
    public final boolean O;
    public final boolean P;
    public final SparseArray Q;
    public final SparseBooleanArray R;

    public oe3(pe3 pe3Var) {
        d(pe3Var);
        this.J = pe3Var.w0;
        this.K = pe3Var.x0;
        this.L = pe3Var.y0;
        this.M = pe3Var.z0;
        this.N = pe3Var.A0;
        this.O = pe3Var.B0;
        this.P = pe3Var.C0;
        SparseArray sparseArray = pe3Var.D0;
        SparseArray sparseArray2 = new SparseArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
        }
        this.Q = sparseArray2;
        this.R = pe3Var.E0.clone();
    }

    @Override
    public final void a(a5c a5cVar) {
        this.H.put(a5cVar.a, a5cVar);
    }

    @Override
    public final d5c b() {
        return new pe3(this);
    }

    @Override
    public final c5c c() {
        super.c();
        return this;
    }

    public oe3() {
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
