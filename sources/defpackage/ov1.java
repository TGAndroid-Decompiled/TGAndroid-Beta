package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class ov1 extends nma {
    public final pa7 Q2;
    public final uv1 R2;

    public ov1(uv1 uv1Var, Activity activity, kw1 kw1Var, ArrayList arrayList, boolean z, boolean z2, iwb iwbVar, boolean z3, pa7 pa7Var) {
        super(activity, kw1Var, arrayList, null, null, z, null, null, false, false, z2, null, iwbVar);
        this.R2 = uv1Var;
        this.Q2 = pa7Var;
        this.R1 = z3;
    }

    @Override
    public final void F() {
        int i;
        kw1 kw1Var = this.R2.a;
        Activity parentActivity = kw1Var.getParentActivity();
        i = ((e) kw1Var).classGuid;
        bm.Y2(parentActivity, i);
        super.F();
        if (kw1Var.a0.getVisibility() == 0) {
            kw1Var.fragmentView.requestLayout();
        }
    }

    @Override
    public final void G0(wn6 wn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int i2;
        kw1 kw1Var = this.R2.a;
        int i3 = kw1.Md;
        kw1Var.i6();
        if (kw1Var.N3 != null && z) {
            if (wn6Var.m() == 1) {
                if (((TLRPC.Dialog) wn6Var.n(0)).id == kw1Var.getUserConfig().e()) {
                    i2 = i;
                    if (m41.b0(kw1Var).h0(i2, ((TLRPC.Dialog) wn6Var.n(0)).id)) {
                        return;
                    }
                } else {
                    i2 = i;
                }
                kw1Var.N3.k(((TLRPC.Dialog) wn6Var.n(0)).id, 53, Integer.valueOf(i2), tL_forumTopic, null, null);
                return;
            }
            kw1Var.N3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(wn6Var.m()), null, null);
        }
    }

    @Override
    public final void H0(View view) {
        zjb zjbVar;
        kw1 kw1Var = this.R2.a;
        ka7 ka7Var = null;
        if (view instanceof qma) {
            zjbVar = bkb.b((qma) view);
        } else {
            zjbVar = null;
        }
        ArrayList arrayList = new ArrayList();
        pa7 pa7Var = this.Q2;
        if (pa7Var.d1() != 0) {
            ka7Var = (ka7) kw1Var.P6.f(pa7Var.d1());
        }
        if (ka7Var != null) {
            arrayList.addAll(ka7Var.d);
        } else {
            arrayList.add(pa7Var);
        }
        gkb D = gkb.D(kw1Var.getParentActivity(), this.a);
        D.S = new jv1(this, D, view, (byte) 0);
        D.U(zjbVar, pgb.x(arrayList));
    }
}
