package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class dv1 extends tpa {
    public final fc7 Q2;
    public final jv1 R2;

    public dv1(jv1 jv1Var, Activity activity, zv1 zv1Var, ArrayList arrayList, boolean z, boolean z2, k0c k0cVar, boolean z3, fc7 fc7Var) {
        super(activity, zv1Var, arrayList, null, null, z, null, null, false, false, z2, null, k0cVar);
        this.R2 = jv1Var;
        this.Q2 = fc7Var;
        this.R1 = z3;
    }

    @Override
    public final void E() {
        int i;
        zv1 zv1Var = this.R2.a;
        Activity parentActivity = zv1Var.getParentActivity();
        i = ((e) zv1Var).classGuid;
        bm.Z2(parentActivity, i);
        super.E();
        if (zv1Var.b0.getVisibility() == 0) {
            zv1Var.fragmentView.requestLayout();
        }
    }

    @Override
    public final void H0(kp6 kp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int i2;
        zv1 zv1Var = this.R2.a;
        int i3 = zv1.Sd;
        zv1Var.h6();
        if (zv1Var.O3 != null && z) {
            if (kp6Var.m() == 1) {
                if (((TLRPC.Dialog) kp6Var.n(0)).id == zv1Var.getUserConfig().e()) {
                    i2 = i;
                    if (j41.b0(zv1Var).h0(i2, ((TLRPC.Dialog) kp6Var.n(0)).id)) {
                        return;
                    }
                } else {
                    i2 = i;
                }
                zv1Var.O3.k(((TLRPC.Dialog) kp6Var.n(0)).id, 53, Integer.valueOf(i2), tL_forumTopic, null, null);
                return;
            }
            zv1Var.O3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(kp6Var.m()), null, null);
        }
    }

    @Override
    public final void I0(View view) {
        rnb rnbVar;
        zv1 zv1Var = this.R2.a;
        ac7 ac7Var = null;
        if (view instanceof wpa) {
            rnbVar = tnb.b((wpa) view);
        } else {
            rnbVar = null;
        }
        ArrayList arrayList = new ArrayList();
        fc7 fc7Var = this.Q2;
        if (fc7Var.g1() != 0) {
            ac7Var = (ac7) zv1Var.Q6.f(fc7Var.g1());
        }
        if (ac7Var != null) {
            arrayList.addAll(ac7Var.d);
        } else {
            arrayList.add(fc7Var);
        }
        xnb D = xnb.D(zv1Var.getParentActivity(), this.a);
        D.S = new yu1(this, D, view, (byte) 0);
        D.U(rnbVar, hkb.x(arrayList));
    }
}
