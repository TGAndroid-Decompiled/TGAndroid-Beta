package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class kv1 extends qna {
    public final xa7 Q2;
    public final qv1 R2;

    public kv1(qv1 qv1Var, Activity activity, gw1 gw1Var, ArrayList arrayList, boolean z, boolean z2, rxb rxbVar, boolean z3, xa7 xa7Var) {
        super(activity, gw1Var, arrayList, null, null, z, null, null, false, false, z2, null, rxbVar);
        this.R2 = qv1Var;
        this.Q2 = xa7Var;
        this.R1 = z3;
    }

    @Override
    public final void E() {
        int i;
        gw1 gw1Var = this.R2.a;
        Activity parentActivity = gw1Var.getParentActivity();
        i = ((e) gw1Var).classGuid;
        bm.Y2(parentActivity, i);
        super.E();
        if (gw1Var.a0.getVisibility() == 0) {
            gw1Var.fragmentView.requestLayout();
        }
    }

    @Override
    public final void G0(ro6 ro6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int i2;
        gw1 gw1Var = this.R2.a;
        int i3 = gw1.Pd;
        gw1Var.h6();
        if (gw1Var.N3 != null && z) {
            if (ro6Var.m() == 1) {
                if (((TLRPC.Dialog) ro6Var.n(0)).id == gw1Var.getUserConfig().e()) {
                    i2 = i;
                    if (m41.b0(gw1Var).h0(i2, ((TLRPC.Dialog) ro6Var.n(0)).id)) {
                        return;
                    }
                } else {
                    i2 = i;
                }
                gw1Var.N3.k(((TLRPC.Dialog) ro6Var.n(0)).id, 53, Integer.valueOf(i2), tL_forumTopic, null, null);
                return;
            }
            gw1Var.N3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(ro6Var.m()), null, null);
        }
    }

    @Override
    public final void H0(View view) {
        glb glbVar;
        gw1 gw1Var = this.R2.a;
        sa7 sa7Var = null;
        if (view instanceof tna) {
            glbVar = ilb.b((tna) view);
        } else {
            glbVar = null;
        }
        ArrayList arrayList = new ArrayList();
        xa7 xa7Var = this.Q2;
        if (xa7Var.d1() != 0) {
            sa7Var = (sa7) gw1Var.P6.f(xa7Var.d1());
        }
        if (sa7Var != null) {
            arrayList.addAll(sa7Var.d);
        } else {
            arrayList.add(xa7Var);
        }
        nlb D = nlb.D(gw1Var.getParentActivity(), this.a);
        D.S = new fv1(this, D, view, (byte) 0);
        D.U(glbVar, whb.x(arrayList));
    }
}
