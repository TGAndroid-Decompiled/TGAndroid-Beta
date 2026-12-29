package defpackage;

import android.view.View;
import android.widget.ScrollView;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class mb2 implements qg9 {
    public final nb2 a;

    public mb2(nb2 nb2Var) {
        this.a = nb2Var;
    }

    @Override
    public final void f(int i, View view) {
        a4d a4dVar;
        int i2;
        int i3;
        int i4;
        nb2 nb2Var = this.a;
        ob2 ob2Var = nb2Var.l3;
        if ((view instanceof jg1) && (a4dVar = ((jg1) view).w) != null) {
            if (a4dVar.editable) {
                if (ob2Var.fragmentView instanceof ScrollView) {
                    ob2Var.a.smoothScrollTo(0, ob2Var.H.getTop() - nm.M(128.0f));
                }
                ob2Var.b.requestFocus();
                nm.J3(ob2Var.b);
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ob2Var.getResourceProvider(), nb2Var.getContext());
            if (a4dVar.active) {
                i2 = 2131743079;
            } else {
                i2 = 2131743086;
            }
            String M0 = fj6.M0(i2, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            if (a4dVar.active) {
                i3 = 2131743078;
            } else {
                i3 = 2131743085;
            }
            zeVar.X = fj6.M0(i3, null);
            if (a4dVar.active) {
                i4 = 2131748967;
            } else {
                i4 = 2131744876;
            }
            alertDialog$Builder.j(fj6.M0(i4, null), new ag(this, a4dVar, view, (byte) 27));
            alertDialog$Builder.g(fj6.M0(2131752532, null), new ay1((byte) 12));
            alertDialog$Builder.o();
        }
    }
}
