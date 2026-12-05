package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class fv1 extends fla {
    public final e97 Q2;
    public final lv1 R2;

    public fv1(lv1 lv1Var, Activity activity, bw1 bw1Var, ArrayList arrayList, boolean z, boolean z2, hvb hvbVar, boolean z3, e97 e97Var) {
        super(activity, bw1Var, arrayList, null, null, z, null, null, false, false, z2, null, hvbVar);
        this.R2 = lv1Var;
        this.Q2 = e97Var;
        this.R1 = z3;
    }

    @Override
    public final void E() {
        int i;
        bw1 bw1Var = this.R2.a;
        Activity parentActivity = bw1Var.getParentActivity();
        i = ((e) bw1Var).classGuid;
        pl.X2(parentActivity, i);
        super.E();
        if (bw1Var.a0.getVisibility() == 0) {
            bw1Var.fragmentView.requestLayout();
        }
    }

    @Override
    public final void G0(lm6 lm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int i2;
        bw1 bw1Var = this.R2.a;
        int i3 = bw1.Md;
        bw1Var.i6();
        if (bw1Var.N3 != null && z) {
            if (lm6Var.m() == 1) {
                if (((TLRPC.Dialog) lm6Var.n(0)).id == bw1Var.getUserConfig().e()) {
                    i2 = i;
                    if (c41.b0(bw1Var).h0(i2, ((TLRPC.Dialog) lm6Var.n(0)).id)) {
                        return;
                    }
                } else {
                    i2 = i;
                }
                bw1Var.N3.k(((TLRPC.Dialog) lm6Var.n(0)).id, 53, Integer.valueOf(i2), tL_forumTopic, null, null);
                return;
            }
            bw1Var.N3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(lm6Var.m()), null, null);
        }
    }

    @Override
    public final void H0(View view) {
        uib uibVar;
        bw1 bw1Var = this.R2.a;
        z87 z87Var = null;
        if (view instanceof ila) {
            uibVar = wib.b((ila) view);
        } else {
            uibVar = null;
        }
        ArrayList arrayList = new ArrayList();
        e97 e97Var = this.Q2;
        if (e97Var.d1() != 0) {
            z87Var = (z87) bw1Var.P6.f(e97Var.d1());
        }
        if (z87Var != null) {
            arrayList.addAll(z87Var.d);
        } else {
            arrayList.add(e97Var);
        }
        bjb D = bjb.D(bw1Var.getParentActivity(), this.a);
        D.S = new av1(this, D, view, (byte) 0);
        D.U(uibVar, lfb.x(arrayList));
    }
}
