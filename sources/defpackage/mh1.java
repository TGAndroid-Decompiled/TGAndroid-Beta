package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class mh1 implements co9 {
    public final uh1 a;

    public mh1(uh1 uh1Var) {
        this.a = uh1Var;
    }

    @Override
    public final void e(int i, View view) {
        int i2;
        int i3;
        int i4;
        boolean z = view instanceof qh1;
        uh1 uh1Var = this.a;
        if (z) {
            qh1 qh1Var = (qh1) view;
            cgc cgcVar = qh1Var.w;
            if (cgcVar != null && !qh1Var.r) {
                if (cgcVar.editable && uh1Var.y == 0) {
                    uh1Var.b.E0(0);
                    uh1Var.l0(true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uh1Var.getResourceProvider(), uh1Var.getParentActivity());
                if (cgcVar.active) {
                    i2 = 2131743113;
                } else {
                    i2 = 2131743120;
                }
                String M0 = qo6.M0(i2, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                if (cgcVar.active) {
                    i3 = 2131743111;
                } else {
                    i3 = 2131743118;
                }
                dfVar.X = qo6.M0(i3, null);
                if (cgcVar.active) {
                    i4 = 2131748967;
                } else {
                    i4 = 2131744909;
                }
                alertDialog$Builder.j(qo6.M0(i4, null), new ap(this, cgcVar, i, view, (byte) 2));
                alertDialog$Builder.g(qo6.M0(2131752532, null), new lo0((byte) 22));
                alertDialog$Builder.o();
            }
        } else if (view instanceof oh1) {
            uh1Var.l0(true);
        }
    }
}
