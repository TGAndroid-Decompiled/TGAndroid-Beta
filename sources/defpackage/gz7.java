package defpackage;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
public final class gz7 extends sn9 {
    public final int a;
    public final kz7 b;
    public final lz7 c;
    public final pz7 d;

    public gz7(pz7 pz7Var, int i, kz7 kz7Var, lz7 lz7Var) {
        this.d = pz7Var;
        this.a = i;
        this.b = kz7Var;
        this.c = lz7Var;
    }

    @Override
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 1) {
            pz7 pz7Var = this.d;
            hz7[] hz7VarArr = pz7Var.b0;
            int i2 = this.a;
            hz7VarArr[i2] = null;
            if (i2 != 2) {
                if (pz7Var.Q && TextUtils.isEmpty(pz7Var.U)) {
                    pz7Var.F0();
                }
            } else if (pz7Var.getParentActivity() != null) {
                cm.w1(pz7Var.getParentActivity().getCurrentFocus());
            }
        }
    }

    @Override
    public final void b(RecyclerView recyclerView, int i, int i2) {
        pz7 pz7Var = this.d;
        pr5 pr5Var = pz7Var.C0;
        if (pr5Var != null) {
            pr5Var.invalidate();
        }
        int i3 = this.a;
        if (i3 != 2) {
            pz7Var.m2();
            pz7Var.d2(i3);
            pz7Var.j2(i3, true);
        }
        lz7 lz7Var = this.c;
        if (i2 >= 0) {
            kz7 kz7Var = this.b;
            if (kz7Var.j3.M0() >= kz7Var.k3.H.size() - 5 && !lz7Var.v) {
                pz7Var.A1(i3, false);
            }
        }
        if (i3 == 1) {
            pz7Var.C1(lz7Var);
        }
        if (pz7Var.f1()) {
            return;
        }
        pz7Var.e2(i3);
        pz7Var.l2(i3);
        pz7Var.L1(i3);
        pz7Var.J1(i3);
    }
}
