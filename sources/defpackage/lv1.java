package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class lv1 extends gma {
    public final ca7 Q2;
    public final rv1 R2;

    public lv1(rv1 rv1Var, Activity activity, hw1 hw1Var, ArrayList arrayList, boolean z, boolean z2, ewb ewbVar, boolean z3, ca7 ca7Var) {
        super(activity, hw1Var, arrayList, null, null, z, null, null, false, false, z2, null, ewbVar);
        this.R2 = rv1Var;
        this.Q2 = ca7Var;
        this.R1 = z3;
    }

    @Override
    public final void E() {
        int i;
        hw1 hw1Var = this.R2.a;
        Activity parentActivity = hw1Var.getParentActivity();
        i = ((e) hw1Var).classGuid;
        am.Y2(parentActivity, i);
        super.E();
        if (hw1Var.a0.getVisibility() == 0) {
            hw1Var.fragmentView.requestLayout();
        }
    }

    @Override
    public final void G0(vn6 vn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int i2;
        hw1 hw1Var = this.R2.a;
        int i3 = hw1.Qd;
        hw1Var.j6();
        if (hw1Var.N3 != null && z) {
            if (vn6Var.m() == 1) {
                if (((TLRPC.Dialog) vn6Var.n(0)).id == hw1Var.getUserConfig().e()) {
                    i2 = i;
                    if (m41.b0(hw1Var).h0(i2, ((TLRPC.Dialog) vn6Var.n(0)).id)) {
                        return;
                    }
                } else {
                    i2 = i;
                }
                hw1Var.N3.k(((TLRPC.Dialog) vn6Var.n(0)).id, 53, Integer.valueOf(i2), tL_forumTopic, null, null);
                return;
            }
            hw1Var.N3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(vn6Var.m()), null, null);
        }
    }

    @Override
    public final void H0(View view) {
        ujb ujbVar;
        hw1 hw1Var = this.R2.a;
        x97 x97Var = null;
        if (view instanceof jma) {
            ujbVar = wjb.b((jma) view);
        } else {
            ujbVar = null;
        }
        ArrayList arrayList = new ArrayList();
        ca7 ca7Var = this.Q2;
        if (ca7Var.d1() != 0) {
            x97Var = (x97) hw1Var.P6.f(ca7Var.d1());
        }
        if (x97Var != null) {
            arrayList.addAll(x97Var.d);
        } else {
            arrayList.add(ca7Var);
        }
        bkb D = bkb.D(hw1Var.getParentActivity(), this.a);
        D.S = new gv1(this, D, view, (byte) 0);
        D.U(ujbVar, kgb.x(arrayList));
    }
}
