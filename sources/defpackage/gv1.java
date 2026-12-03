package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class gv1 extends zja {
    public final u87 Q2;
    public final mv1 R2;

    public gv1(mv1 mv1Var, Activity activity, cw1 cw1Var, ArrayList arrayList, boolean z, boolean z2, stb stbVar, boolean z3, u87 u87Var) {
        super(activity, cw1Var, arrayList, null, null, z, null, null, false, false, z2, null, stbVar);
        this.R2 = mv1Var;
        this.Q2 = u87Var;
        this.R1 = z3;
    }

    @Override
    public final void E() {
        int i;
        cw1 cw1Var = this.R2.a;
        Activity parentActivity = cw1Var.getParentActivity();
        i = ((e) cw1Var).classGuid;
        pl.X2(parentActivity, i);
        super.E();
        if (cw1Var.a0.getVisibility() == 0) {
            cw1Var.fragmentView.requestLayout();
        }
    }

    @Override
    public final void G0(bm6 bm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int i2;
        cw1 cw1Var = this.R2.a;
        int i3 = cw1.Hd;
        cw1Var.i6();
        if (cw1Var.N3 != null && z) {
            if (bm6Var.m() == 1) {
                if (((TLRPC.Dialog) bm6Var.n(0)).id == cw1Var.getUserConfig().e()) {
                    i2 = i;
                    if (c41.b0(cw1Var).h0(i2, ((TLRPC.Dialog) bm6Var.n(0)).id)) {
                        return;
                    }
                } else {
                    i2 = i;
                }
                cw1Var.N3.k(((TLRPC.Dialog) bm6Var.n(0)).id, 53, Integer.valueOf(i2), tL_forumTopic, null, null);
                return;
            }
            cw1Var.N3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(bm6Var.m()), null, null);
        }
    }

    @Override
    public final void H0(View view) {
        hhb hhbVar;
        cw1 cw1Var = this.R2.a;
        p87 p87Var = null;
        if (view instanceof cka) {
            hhbVar = jhb.b((cka) view);
        } else {
            hhbVar = null;
        }
        ArrayList arrayList = new ArrayList();
        u87 u87Var = this.Q2;
        if (u87Var.d1() != 0) {
            p87Var = (p87) cw1Var.P6.f(u87Var.d1());
        }
        if (p87Var != null) {
            arrayList.addAll(p87Var.d);
        } else {
            arrayList.add(u87Var);
        }
        ohb D = ohb.D(cw1Var.getParentActivity(), this.a);
        D.S = new bv1(this, D, view, (byte) 0);
        D.U(hhbVar, wdb.x(arrayList));
    }
}
