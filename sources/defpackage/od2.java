package defpackage;

import android.view.View;
import android.widget.ScrollView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class od2 implements co9 {
    public final pd2 a;

    public od2(pd2 pd2Var) {
        this.a = pd2Var;
    }

    @Override
    public final void e(int i, View view) {
        cgc cgcVar;
        int i2;
        int i3;
        int i4;
        pd2 pd2Var = this.a;
        qd2 qd2Var = pd2Var.l3;
        if ((view instanceof qh1) && (cgcVar = ((qh1) view).w) != null) {
            if (cgcVar.editable) {
                if (qd2Var.fragmentView instanceof ScrollView) {
                    qd2Var.a.smoothScrollTo(0, qd2Var.H.getTop() - an.M(128.0f));
                }
                qd2Var.b.requestFocus();
                an.J3(qd2Var.b);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qd2Var.getResourceProvider(), pd2Var.getContext());
            if (cgcVar.active) {
                i2 = 2131743113;
            } else {
                i2 = 2131743120;
            }
            String M0 = qo6.M0(i2, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            if (cgcVar.active) {
                i3 = 2131743112;
            } else {
                i3 = 2131743119;
            }
            dfVar.X = qo6.M0(i3, null);
            if (cgcVar.active) {
                i4 = 2131748967;
            } else {
                i4 = 2131744909;
            }
            alertDialog$Builder.j(qo6.M0(i4, null), new dg(this, cgcVar, view, (byte) 27));
            alertDialog$Builder.g(qo6.M0(2131752532, null), new uz1((byte) 12));
            alertDialog$Builder.o();
        }
    }
}
