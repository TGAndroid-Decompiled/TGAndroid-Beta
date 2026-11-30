package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class gu1 extends xga {
    public final y57 U2;
    public final mu1 V2;

    public gu1(mu1 mu1Var, Activity activity, cv1 cv1Var, ArrayList arrayList, boolean z, boolean z2, kqb kqbVar, boolean z3, y57 y57Var) {
        super(activity, cv1Var, arrayList, null, null, z, null, null, false, false, z2, null, kqbVar);
        this.V2 = mu1Var;
        this.U2 = y57Var;
        this.V1 = z3;
    }

    @Override
    public final void H() {
        int i;
        cv1 cv1Var = this.V2.a;
        Activity parentActivity = cv1Var.getParentActivity();
        i = ((e) cv1Var).classGuid;
        gl.W2(parentActivity, i);
        super.H();
        if (cv1Var.a0.getVisibility() == 0) {
            cv1Var.fragmentView.requestLayout();
        }
    }

    @Override
    public final void M0(ej6 ej6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int i2;
        cv1 cv1Var = this.V2.a;
        int i3 = cv1.Bd;
        cv1Var.h6();
        if (cv1Var.N3 != null && z) {
            if (ej6Var.m() == 1) {
                if (((TLRPC.Dialog) ej6Var.n(0)).id == cv1Var.getUserConfig().e()) {
                    i2 = i;
                    if (e31.b0(cv1Var).h0(i2, ((TLRPC.Dialog) ej6Var.n(0)).id)) {
                        return;
                    }
                } else {
                    i2 = i;
                }
                cv1Var.N3.k(((TLRPC.Dialog) ej6Var.n(0)).id, 53, Integer.valueOf(i2), tL_forumTopic, null, null);
                return;
            }
            cv1Var.N3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(ej6Var.m()), null, null);
        }
    }

    @Override
    public final void N0(View view) {
        ceb cebVar;
        cv1 cv1Var = this.V2.a;
        t57 t57Var = null;
        if (view instanceof aha) {
            cebVar = eeb.b((aha) view);
        } else {
            cebVar = null;
        }
        ArrayList arrayList = new ArrayList();
        y57 y57Var = this.U2;
        if (y57Var.c1() != 0) {
            t57Var = (t57) cv1Var.P6.f(y57Var.c1());
        }
        if (t57Var != null) {
            arrayList.addAll(t57Var.d);
        } else {
            arrayList.add(y57Var);
        }
        jeb D = jeb.D(cv1Var.getParentActivity(), this.a);
        D.S = new bu1(this, D, view, (byte) 0);
        D.U(cebVar, rab.x(arrayList));
    }
}
