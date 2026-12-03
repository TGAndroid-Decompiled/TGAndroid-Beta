package defpackage;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
public final class nq7 extends ed9 {
    public final int a;
    public final sq7 b;
    public final tq7 c;
    public final wq7 d;

    public nq7(wq7 wq7Var, int i, sq7 sq7Var, tq7 tq7Var) {
        this.d = wq7Var;
        this.a = i;
        this.b = sq7Var;
        this.c = tq7Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            wq7 wq7Var = this.d;
            pq7[] pq7VarArr = wq7Var.Y;
            int i2 = this.a;
            pq7VarArr[i2] = null;
            if (i2 != 2) {
                if (wq7Var.N && TextUtils.isEmpty(wq7Var.R)) {
                    wq7Var.n0();
                }
            } else if (wq7Var.getParentActivity() != null) {
                ol.u1(wq7Var.getParentActivity().getCurrentFocus());
            }
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        wq7 wq7Var = this.d;
        int i3 = this.a;
        if (i3 != 2) {
            wq7Var.x1();
            wq7Var.p1(i3);
            wq7Var.u1(i3, true);
        }
        tq7 tq7Var = this.c;
        if (i2 >= 0) {
            sq7 sq7Var = this.b;
            if (sq7Var.f3.M0() >= sq7Var.g3.E.size() - 5 && !tq7Var.v) {
                wq7Var.S0(i3, false);
            }
        }
        if (i3 == 1) {
            wq7Var.T0(tq7Var);
        }
        if (wq7Var.H0()) {
            return;
        }
        wq7Var.w1(i3);
        wq7Var.b1(i3);
        wq7Var.Z0(i3);
    }
}
