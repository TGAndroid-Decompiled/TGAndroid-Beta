package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;
public final class ag3 extends exe {
    public final boolean J;
    public final boolean K;
    public final boolean L;
    public final boolean M;
    public boolean N;
    public final boolean O;
    public final boolean P;
    public final SparseArray Q;
    public final SparseBooleanArray R;

    public ag3(bg3 bg3Var) {
        d(bg3Var);
        this.J = bg3Var.w0;
        this.K = bg3Var.x0;
        this.L = bg3Var.y0;
        this.M = bg3Var.z0;
        this.N = bg3Var.A0;
        this.O = bg3Var.B0;
        this.P = bg3Var.C0;
        SparseArray sparseArray = bg3Var.D0;
        SparseArray sparseArray2 = new SparseArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
        }
        this.Q = sparseArray2;
        this.R = bg3Var.E0.clone();
    }

    @Override
    public final void a(cxe cxeVar) {
        this.H.put(cxeVar.a, cxeVar);
    }

    @Override
    public final fxe b() {
        return new bg3(this);
    }

    @Override
    public final exe c() {
        super.c();
        return this;
    }

    public ag3() {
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
