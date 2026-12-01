package defpackage;

import android.app.Activity;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class su1 extends ija {
    public final a87 Q2;
    public final yu1 R2;

    public su1(yu1 yu1Var, Activity activity, ov1 ov1Var, ArrayList arrayList, boolean z, boolean z2, ysb ysbVar, boolean z3, a87 a87Var) {
        super(activity, ov1Var, arrayList, null, null, z, null, null, false, false, z2, null, ysbVar);
        this.R2 = yu1Var;
        this.Q2 = a87Var;
        this.R1 = z3;
    }

    @Override
    public final void F() {
        int i;
        ov1 ov1Var = this.R2.a;
        Activity parentActivity = ov1Var.getParentActivity();
        i = ((e) ov1Var).classGuid;
        gl.W2(parentActivity, i);
        super.F();
        if (ov1Var.a0.getVisibility() == 0) {
            ov1Var.fragmentView.requestLayout();
        }
    }

    @Override
    public final void G0(gl6 gl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int i2;
        ov1 ov1Var = this.R2.a;
        int i3 = ov1.Ed;
        ov1Var.h6();
        if (ov1Var.N3 != null && z) {
            if (gl6Var.m() == 1) {
                if (((TLRPC.Dialog) gl6Var.n(0)).id == ov1Var.getUserConfig().e()) {
                    i2 = i;
                    if (p31.b0(ov1Var).h0(i2, ((TLRPC.Dialog) gl6Var.n(0)).id)) {
                        return;
                    }
                } else {
                    i2 = i;
                }
                ov1Var.N3.k(((TLRPC.Dialog) gl6Var.n(0)).id, 53, Integer.valueOf(i2), tL_forumTopic, null, null);
                return;
            }
            ov1Var.N3.k(0L, 53, Integer.valueOf(i), Integer.valueOf(gl6Var.m()), null, null);
        }
    }

    @Override
    public final void H0(View view) {
        ngb ngbVar;
        ov1 ov1Var = this.R2.a;
        v77 v77Var = null;
        if (view instanceof lja) {
            ngbVar = pgb.b((lja) view);
        } else {
            ngbVar = null;
        }
        ArrayList arrayList = new ArrayList();
        a87 a87Var = this.Q2;
        if (a87Var.c1() != 0) {
            v77Var = (v77) ov1Var.P6.f(a87Var.c1());
        }
        if (v77Var != null) {
            arrayList.addAll(v77Var.d);
        } else {
            arrayList.add(a87Var);
        }
        ugb D = ugb.D(ov1Var.getParentActivity(), this.a);
        D.S = new nu1(this, D, view, (byte) 0);
        D.U(ngbVar, cdb.x(arrayList));
    }
}
