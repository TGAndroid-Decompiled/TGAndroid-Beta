package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class gv1 extends rma {
    public final xa7 T2;
    public final kv1 U2;

    public gv1(kv1 kv1Var, Activity activity, yv1 yv1Var, ArrayList arrayList, boolean z, boolean z2, wie wieVar, boolean z3, xa7 xa7Var) {
        super(activity, yv1Var, arrayList, null, null, z, null, null, false, false, z2, null, wieVar);
        this.U2 = kv1Var;
        this.T2 = xa7Var;
        this.U1 = z3;
    }

    @Override
    public final void C() {
        int i;
        yv1 yv1Var = this.U2.a;
        Activity parentActivity = yv1Var.getParentActivity();
        i = ((e) yv1Var).classGuid;
        nm.a3(parentActivity, i);
        super.C();
        if (yv1Var.e0.getVisibility() == 0) {
            yv1Var.fragmentView.requestLayout();
        }
    }

    @Override
    public final void H0(xo6 xo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int i2;
        yv1 yv1Var = this.U2.a;
        int i3 = yv1.Yd;
        yv1Var.o6();
        if (yv1Var.R3 != null && z) {
            if (xo6Var.m() == 1) {
                if (((yxb) xo6Var.n(0)).id == yv1Var.getUserConfig().e()) {
                    i2 = i;
                    if (u41.b0(yv1Var).h0(i2, ((yxb) xo6Var.n(0)).id)) {
                        return;
                    }
                } else {
                    i2 = i;
                }
                yv1Var.R3.k(((yxb) xo6Var.n(0)).id, 53, Integer.valueOf(i2), tL_forumTopic, null, null);
                return;
            }
            yv1Var.R3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(xo6Var.m()), null, null);
        }
    }

    @Override
    public final void I0(View view) {
        qjb qjbVar;
        yv1 yv1Var = this.U2.a;
        ra7 ra7Var = null;
        if (view instanceof uma) {
            qjbVar = sjb.b((uma) view);
        } else {
            qjbVar = null;
        }
        ArrayList arrayList = new ArrayList();
        xa7 xa7Var = this.T2;
        if (xa7Var.h1() != 0) {
            ra7Var = (ra7) yv1Var.U6.f(xa7Var.h1());
        }
        if (ra7Var != null) {
            arrayList.addAll(ra7Var.d);
        } else {
            arrayList.add(xa7Var);
        }
        xjb D = xjb.D(yv1Var.getParentActivity(), this.a);
        D.V = new bv1(this, D, view, (byte) 0);
        D.U(qjbVar, kgb.x(arrayList));
    }
}
