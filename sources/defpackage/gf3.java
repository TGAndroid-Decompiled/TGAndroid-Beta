package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;
public final class gf3 extends z7c {
    public final boolean J;
    public final boolean K;
    public final boolean L;
    public final boolean M;
    public final boolean N;
    public final boolean O;
    public final boolean P;
    public final SparseArray Q;
    public final SparseBooleanArray R;

    public gf3(hf3 hf3Var) {
        d(hf3Var);
        this.J = hf3Var.w0;
        this.K = hf3Var.x0;
        this.L = hf3Var.y0;
        this.M = hf3Var.z0;
        this.N = hf3Var.A0;
        this.O = hf3Var.B0;
        this.P = hf3Var.C0;
        SparseArray sparseArray = hf3Var.D0;
        SparseArray sparseArray2 = new SparseArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
        }
        this.Q = sparseArray2;
        this.R = hf3Var.E0.clone();
    }

    @Override
    public final void a(x7c x7cVar) {
        this.H.put(x7cVar.a, x7cVar);
    }

    @Override
    public final a8c b() {
        return new hf3(this);
    }

    @Override
    public final z7c c() {
        super.c();
        return this;
    }

    public gf3() {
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
