package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class fv1 extends zja {
    public final t87 Q2;
    public final lv1 R2;

    public fv1(lv1 lv1Var, Activity activity, bw1 bw1Var, ArrayList arrayList, boolean z, boolean z2, stb stbVar, boolean z3, t87 t87Var) {
        super(activity, bw1Var, arrayList, null, null, z, null, null, false, false, z2, null, stbVar);
        this.R2 = lv1Var;
        this.Q2 = t87Var;
        this.R1 = z3;
    }

    @Override
    public final void E() {
        int i;
        bw1 bw1Var = this.R2.a;
        Activity parentActivity = bw1Var.getParentActivity();
        i = ((e) bw1Var).classGuid;
        ol.W2(parentActivity, i);
        super.E();
        if (bw1Var.a0.getVisibility() == 0) {
            bw1Var.fragmentView.requestLayout();
        }
    }

    @Override
    public final void G0(am6 am6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int i2;
        bw1 bw1Var = this.R2.a;
        int i3 = bw1.Ed;
        bw1Var.i6();
        if (bw1Var.N3 != null && z) {
            if (am6Var.m() == 1) {
                if (((TLRPC.Dialog) am6Var.n(0)).id == bw1Var.getUserConfig().e()) {
                    i2 = i;
                    if (b41.b0(bw1Var).h0(i2, ((TLRPC.Dialog) am6Var.n(0)).id)) {
                        return;
                    }
                } else {
                    i2 = i;
                }
                bw1Var.N3.k(((TLRPC.Dialog) am6Var.n(0)).id, 53, Integer.valueOf(i2), tL_forumTopic, null, null);
                return;
            }
            bw1Var.N3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(am6Var.m()), null, null);
        }
    }

    @Override
    public final void H0(View view) {
        hhb hhbVar;
        bw1 bw1Var = this.R2.a;
        o87 o87Var = null;
        if (view instanceof cka) {
            hhbVar = jhb.b((cka) view);
        } else {
            hhbVar = null;
        }
        ArrayList arrayList = new ArrayList();
        t87 t87Var = this.Q2;
        if (t87Var.c1() != 0) {
            o87Var = (o87) bw1Var.P6.f(t87Var.c1());
        }
        if (o87Var != null) {
            arrayList.addAll(o87Var.d);
        } else {
            arrayList.add(t87Var);
        }
        ohb D = ohb.D(bw1Var.getParentActivity(), this.a);
        D.S = new av1(this, D, view, (byte) 0);
        D.U(hhbVar, wdb.x(arrayList));
    }
}
