package defpackage;

import android.view.View;
import android.widget.ScrollView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class lb2 implements ye9 {
    public final mb2 a;

    public lb2(mb2 mb2Var) {
        this.a = mb2Var;
    }

    @Override
    public final void f(int i, View view) {
        g1d g1dVar;
        int i2;
        int i3;
        int i4;
        mb2 mb2Var = this.a;
        nb2 nb2Var = mb2Var.l3;
        if ((view instanceof ig1) && (g1dVar = ((ig1) view).w) != null) {
            if (g1dVar.editable) {
                if (nb2Var.fragmentView instanceof ScrollView) {
                    nb2Var.a.smoothScrollTo(0, nb2Var.H.getTop() - nm.M(128.0f));
                }
                nb2Var.b.requestFocus();
                nm.J3(nb2Var.b);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nb2Var.getResourceProvider(), mb2Var.getContext());
            if (g1dVar.active) {
                i2 = 2131743113;
            } else {
                i2 = 2131743120;
            }
            String M0 = ki6.M0(i2, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            if (g1dVar.active) {
                i3 = 2131743112;
            } else {
                i3 = 2131743119;
            }
            zeVar.X = ki6.M0(i3, null);
            if (g1dVar.active) {
                i4 = 2131748967;
            } else {
                i4 = 2131744909;
            }
            alertDialog$Builder.j(ki6.M0(i4, null), new ag(this, g1dVar, view, (byte) 27));
            alertDialog$Builder.g(ki6.M0(2131752532, null), new zx1((byte) 12));
            alertDialog$Builder.o();
        }
    }
}
