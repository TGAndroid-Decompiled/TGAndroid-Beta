package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;
public final class vi3 extends d6e {
    public final boolean J;
    public final boolean K;
    public final boolean L;
    public final boolean M;
    public boolean N;
    public final boolean O;
    public final boolean P;
    public final SparseArray Q;
    public final SparseBooleanArray R;

    public vi3(wi3 wi3Var) {
        d(wi3Var);
        this.J = wi3Var.w0;
        this.K = wi3Var.x0;
        this.L = wi3Var.y0;
        this.M = wi3Var.z0;
        this.N = wi3Var.A0;
        this.O = wi3Var.B0;
        this.P = wi3Var.C0;
        SparseArray sparseArray = wi3Var.D0;
        SparseArray sparseArray2 = new SparseArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
        }
        this.Q = sparseArray2;
        this.R = wi3Var.E0.clone();
    }

    @Override
    public final void a(b6e b6eVar) {
        this.H.put(b6eVar.a, b6eVar);
    }

    @Override
    public final e6e b() {
        return new wi3(this);
    }

    @Override
    public final d6e c() {
        super.c();
        return this;
    }

    public vi3() {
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
