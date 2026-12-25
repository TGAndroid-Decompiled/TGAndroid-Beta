package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ax1 extends jwa {
    public final qh7 T2;
    public final gx1 U2;

    public ax1(gx1 gx1Var, Activity activity, wx1 wx1Var, ArrayList arrayList, boolean z, boolean z2, z6c z6cVar, boolean z3, qh7 qh7Var) {
        super(activity, wx1Var, arrayList, null, null, z, null, null, false, false, z2, null, z6cVar);
        this.U2 = gx1Var;
        this.T2 = qh7Var;
        this.U1 = z3;
    }

    @Override
    public final void D() {
        int i;
        wx1 wx1Var = this.U2.a;
        Activity parentActivity = wx1Var.getParentActivity();
        i = ((e) wx1Var).classGuid;
        cn.Z2(parentActivity, i);
        super.D();
        if (wx1Var.e0.getVisibility() == 0) {
            wx1Var.fragmentView.requestLayout();
        }
    }

    @Override
    public final void H0(jv6 jv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int i2;
        wx1 wx1Var = this.U2.a;
        int i3 = wx1.Xd;
        wx1Var.o6();
        if (wx1Var.R3 != null && z) {
            if (jv6Var.m() == 1) {
                if (((TLRPC.Dialog) jv6Var.n(0)).id == wx1Var.getUserConfig().e()) {
                    i2 = i;
                    if (b61.b0(wx1Var).h0(i2, ((TLRPC.Dialog) jv6Var.n(0)).id)) {
                        return;
                    }
                } else {
                    i2 = i;
                }
                wx1Var.R3.k(((TLRPC.Dialog) jv6Var.n(0)).id, 53, Integer.valueOf(i2), tL_forumTopic, null, null);
                return;
            }
            wx1Var.R3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(jv6Var.m()), null, null);
        }
    }

    @Override
    public final void I0(View view) {
        nub nubVar;
        wx1 wx1Var = this.U2.a;
        lh7 lh7Var = null;
        if (view instanceof mwa) {
            nubVar = pub.b((mwa) view);
        } else {
            nubVar = null;
        }
        ArrayList arrayList = new ArrayList();
        qh7 qh7Var = this.T2;
        if (qh7Var.g1() != 0) {
            lh7Var = (lh7) wx1Var.T6.f(qh7Var.g1());
        }
        if (lh7Var != null) {
            arrayList.addAll(lh7Var.d);
        } else {
            arrayList.add(qh7Var);
        }
        uub D = uub.D(wx1Var.getParentActivity(), this.a);
        D.V = new vw1(this, D, view, (byte) 0);
        D.U(nubVar, crb.x(arrayList));
    }
}
