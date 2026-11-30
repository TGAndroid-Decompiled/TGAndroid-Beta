package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;
public final class rd3 extends z5c {
    public final boolean J;
    public final boolean K;
    public final boolean L;
    public final boolean M;
    public final boolean N;
    public final boolean O;
    public final boolean P;
    public final SparseArray Q;
    public final SparseBooleanArray R;

    public rd3(sd3 sd3Var) {
        d(sd3Var);
        this.J = sd3Var.w0;
        this.K = sd3Var.x0;
        this.L = sd3Var.y0;
        this.M = sd3Var.z0;
        this.N = sd3Var.A0;
        this.O = sd3Var.B0;
        this.P = sd3Var.C0;
        SparseArray sparseArray = sd3Var.D0;
        SparseArray sparseArray2 = new SparseArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
        }
        this.Q = sparseArray2;
        this.R = sd3Var.E0.clone();
    }

    @Override
    public final void a(x5c x5cVar) {
        this.H.put(x5cVar.a, x5cVar);
    }

    @Override
    public final a6c b() {
        return new sd3(this);
    }

    @Override
    public final z5c c() {
        super.c();
        return this;
    }

    public rd3() {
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
