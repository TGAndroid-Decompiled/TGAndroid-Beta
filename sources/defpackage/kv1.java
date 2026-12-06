package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class kv1 extends qla {
    public final k97 Q2;
    public final qv1 R2;

    public kv1(qv1 qv1Var, Activity activity, gw1 gw1Var, ArrayList arrayList, boolean z, boolean z2, nvb nvbVar, boolean z3, k97 k97Var) {
        super(activity, gw1Var, arrayList, null, null, z, null, null, false, false, z2, null, nvbVar);
        this.R2 = qv1Var;
        this.Q2 = k97Var;
        this.R1 = z3;
    }

    @Override
    public final void E() {
        int i;
        gw1 gw1Var = this.R2.a;
        Activity parentActivity = gw1Var.getParentActivity();
        i = ((e) gw1Var).classGuid;
        ul.X2(parentActivity, i);
        super.E();
        if (gw1Var.a0.getVisibility() == 0) {
            gw1Var.fragmentView.requestLayout();
        }
    }

    @Override
    public final void G0(qm6 qm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int i2;
        gw1 gw1Var = this.R2.a;
        int i3 = gw1.Md;
        gw1Var.i6();
        if (gw1Var.N3 != null && z) {
            if (qm6Var.m() == 1) {
                if (((TLRPC.Dialog) qm6Var.n(0)).id == gw1Var.getUserConfig().e()) {
                    i2 = i;
                    if (h41.b0(gw1Var).h0(i2, ((TLRPC.Dialog) qm6Var.n(0)).id)) {
                        return;
                    }
                } else {
                    i2 = i;
                }
                gw1Var.N3.k(((TLRPC.Dialog) qm6Var.n(0)).id, 53, Integer.valueOf(i2), tL_forumTopic, null, null);
                return;
            }
            gw1Var.N3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(qm6Var.m()), null, null);
        }
    }

    @Override
    public final void H0(View view) {
        djb djbVar;
        gw1 gw1Var = this.R2.a;
        f97 f97Var = null;
        if (view instanceof tla) {
            djbVar = fjb.b((tla) view);
        } else {
            djbVar = null;
        }
        ArrayList arrayList = new ArrayList();
        k97 k97Var = this.Q2;
        if (k97Var.d1() != 0) {
            f97Var = (f97) gw1Var.P6.f(k97Var.d1());
        }
        if (f97Var != null) {
            arrayList.addAll(f97Var.d);
        } else {
            arrayList.add(k97Var);
        }
        kjb D = kjb.D(gw1Var.getParentActivity(), this.a);
        D.S = new fv1(this, D, view, (byte) 0);
        D.U(djbVar, ufb.x(arrayList));
    }
}
