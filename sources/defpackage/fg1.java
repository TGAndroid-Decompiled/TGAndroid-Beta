package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class fg1 implements qg9 {
    public final ng1 a;

    public fg1(ng1 ng1Var) {
        this.a = ng1Var;
    }

    @Override
    public final void f(int i, View view) {
        int i2;
        int i3;
        int i4;
        boolean z = view instanceof jg1;
        ng1 ng1Var = this.a;
        if (z) {
            jg1 jg1Var = (jg1) view;
            a4d a4dVar = jg1Var.w;
            if (a4dVar != null && !jg1Var.r) {
                if (a4dVar.editable && ng1Var.y == 0) {
                    ng1Var.b.E0(0);
                    ng1Var.l0(true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ng1Var.getResourceProvider(), ng1Var.getParentActivity());
                if (a4dVar.active) {
                    i2 = 2131743079;
                } else {
                    i2 = 2131743086;
                }
                String M0 = fj6.M0(i2, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                if (a4dVar.active) {
                    i3 = 2131743077;
                } else {
                    i3 = 2131743084;
                }
                zeVar.X = fj6.M0(i3, null);
                if (a4dVar.active) {
                    i4 = 2131748967;
                } else {
                    i4 = 2131744876;
                }
                alertDialog$Builder.j(fj6.M0(i4, null), new no(this, a4dVar, i, view, (byte) 2));
                alertDialog$Builder.g(fj6.M0(2131752532, null), new pn0((byte) 22));
                alertDialog$Builder.o();
            }
        } else if (view instanceof hg1) {
            ng1Var.l0(true);
        }
    }
}
