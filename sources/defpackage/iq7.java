package defpackage;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
public final class iq7 extends hc9 {
    public final int a;
    public final mq7 b;
    public final nq7 c;
    public final rq7 d;

    public iq7(rq7 rq7Var, int i, mq7 mq7Var, nq7 nq7Var) {
        this.d = rq7Var;
        this.a = i;
        this.b = mq7Var;
        this.c = nq7Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            rq7 rq7Var = this.d;
            jq7[] jq7VarArr = rq7Var.b0;
            int i2 = this.a;
            jq7VarArr[i2] = null;
            if (i2 != 2) {
                if (rq7Var.Q && TextUtils.isEmpty(rq7Var.U)) {
                    rq7Var.D0();
                }
            } else if (rq7Var.getParentActivity() != null) {
                pm.x1(rq7Var.getParentActivity().getCurrentFocus());
            }
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        rq7 rq7Var = this.d;
        wj5 wj5Var = rq7Var.F0;
        if (wj5Var != null) {
            wj5Var.invalidate();
        }
        int i3 = this.a;
        if (i3 == 0) {
            rq7Var.B1();
        }
        if (i3 != 2) {
            rq7Var.m2();
            rq7Var.d2(i3);
            rq7Var.j2(i3, true);
        }
        nq7 nq7Var = this.c;
        if (i2 >= 0) {
            mq7 mq7Var = this.b;
            if (mq7Var.i3.M0() >= mq7Var.j3.H.size() - 5 && !nq7Var.w) {
                rq7Var.y1(i3, false);
            }
        }
        if (i3 == 1) {
            rq7Var.z1(nq7Var);
        }
        if (rq7Var.c1()) {
            return;
        }
        rq7Var.e2(i3);
        rq7Var.l2(i3);
        rq7Var.J1(i3);
        rq7Var.H1(i3);
    }
}
