package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class kv1 extends wna {
    public final db7 Q2;
    public final qv1 R2;

    public kv1(qv1 qv1Var, Activity activity, gw1 gw1Var, ArrayList arrayList, boolean z, boolean z2, cyb cybVar, boolean z3, db7 db7Var) {
        super(activity, gw1Var, arrayList, null, null, z, null, null, false, false, z2, null, cybVar);
        this.R2 = qv1Var;
        this.Q2 = db7Var;
        this.R1 = z3;
    }

    @Override
    public final void F() {
        int i;
        gw1 gw1Var = this.R2.a;
        Activity parentActivity = gw1Var.getParentActivity();
        i = ((e) gw1Var).classGuid;
        bm.Y2(parentActivity, i);
        super.F();
        if (gw1Var.a0.getVisibility() == 0) {
            gw1Var.fragmentView.requestLayout();
        }
    }

    @Override
    public final void G0(wo6 wo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int i2;
        gw1 gw1Var = this.R2.a;
        int i3 = gw1.Pd;
        gw1Var.h6();
        if (gw1Var.N3 != null && z) {
            if (wo6Var.m() == 1) {
                if (((TLRPC.Dialog) wo6Var.n(0)).id == gw1Var.getUserConfig().e()) {
                    i2 = i;
                    if (m41.b0(gw1Var).h0(i2, ((TLRPC.Dialog) wo6Var.n(0)).id)) {
                        return;
                    }
                } else {
                    i2 = i;
                }
                gw1Var.N3.k(((TLRPC.Dialog) wo6Var.n(0)).id, 53, Integer.valueOf(i2), tL_forumTopic, null, null);
                return;
            }
            gw1Var.N3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(wo6Var.m()), null, null);
        }
    }

    @Override
    public final void H0(View view) {
        slb slbVar;
        gw1 gw1Var = this.R2.a;
        ya7 ya7Var = null;
        if (view instanceof zna) {
            slbVar = ulb.b((zna) view);
        } else {
            slbVar = null;
        }
        ArrayList arrayList = new ArrayList();
        db7 db7Var = this.Q2;
        if (db7Var.d1() != 0) {
            ya7Var = (ya7) gw1Var.P6.f(db7Var.d1());
        }
        if (ya7Var != null) {
            arrayList.addAll(ya7Var.d);
        } else {
            arrayList.add(db7Var);
        }
        zlb D = zlb.D(gw1Var.getParentActivity(), this.a);
        D.S = new fv1(this, D, view, (byte) 0);
        D.U(slbVar, iib.x(arrayList));
    }
}
