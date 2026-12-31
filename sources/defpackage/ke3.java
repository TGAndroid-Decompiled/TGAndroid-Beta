package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;
public final class ke3 extends q8f {
    public final boolean J;
    public final boolean K;
    public final boolean L;
    public final boolean M;
    public boolean N;
    public final boolean O;
    public final boolean P;
    public final SparseArray Q;
    public final SparseBooleanArray R;

    public ke3(le3 le3Var) {
        d(le3Var);
        this.J = le3Var.w0;
        this.K = le3Var.x0;
        this.L = le3Var.y0;
        this.M = le3Var.z0;
        this.N = le3Var.A0;
        this.O = le3Var.B0;
        this.P = le3Var.C0;
        SparseArray sparseArray = le3Var.D0;
        SparseArray sparseArray2 = new SparseArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
        }
        this.Q = sparseArray2;
        this.R = le3Var.E0.clone();
    }

    @Override
    public final void a(o8f o8fVar) {
        this.H.put(o8fVar.a, o8fVar);
    }

    @Override
    public final r8f b() {
        return new le3(this);
    }

    @Override
    public final q8f c() {
        super.c();
        return this;
    }

    public ke3() {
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
