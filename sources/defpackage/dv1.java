package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class dv1 extends dha {
    public final s67 U2;
    public final jv1 V2;

    public dv1(jv1 jv1Var, Activity activity, zv1 zv1Var, ArrayList arrayList, boolean z, boolean z2, wqb wqbVar, boolean z3, s67 s67Var) {
        super(activity, zv1Var, arrayList, null, null, z, null, null, false, false, z2, null, wqbVar);
        this.V2 = jv1Var;
        this.U2 = s67Var;
        this.V1 = z3;
    }

    @Override
    public final void H() {
        int i;
        zv1 zv1Var = this.V2.a;
        Activity parentActivity = zv1Var.getParentActivity();
        i = ((e) zv1Var).classGuid;
        hm.V2(parentActivity, i);
        super.H();
        if (zv1Var.a0.getVisibility() == 0) {
            zv1Var.fragmentView.requestLayout();
        }
    }

    @Override
    public final void M0(zj6 zj6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int i2;
        zv1 zv1Var = this.V2.a;
        int i3 = zv1.Dd;
        zv1Var.i6();
        if (zv1Var.N3 != null && z) {
            if (zj6Var.m() == 1) {
                if (((TLRPC.Dialog) zj6Var.n(0)).id == zv1Var.getUserConfig().e()) {
                    i2 = i;
                    if (d41.b0(zv1Var).h0(i2, ((TLRPC.Dialog) zj6Var.n(0)).id)) {
                        return;
                    }
                } else {
                    i2 = i;
                }
                zv1Var.N3.k(((TLRPC.Dialog) zj6Var.n(0)).id, 53, Integer.valueOf(i2), tL_forumTopic, null, null);
                return;
            }
            zv1Var.N3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(zj6Var.m()), null, null);
        }
    }

    @Override
    public final void N0(View view) {
        leb lebVar;
        zv1 zv1Var = this.V2.a;
        n67 n67Var = null;
        if (view instanceof hha) {
            lebVar = neb.b((hha) view);
        } else {
            lebVar = null;
        }
        ArrayList arrayList = new ArrayList();
        s67 s67Var = this.U2;
        if (s67Var.c1() != 0) {
            n67Var = (n67) zv1Var.P6.f(s67Var.c1());
        }
        if (n67Var != null) {
            arrayList.addAll(n67Var.d);
        } else {
            arrayList.add(s67Var);
        }
        seb D = seb.D(zv1Var.getParentActivity(), this.a);
        D.S = new yu1(this, D, view, (byte) 0);
        D.U(lebVar, zab.x(arrayList));
    }
}
