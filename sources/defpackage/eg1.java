package defpackage;

import android.view.View;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class eg1 implements ye9 {
    public final mg1 a;

    public eg1(mg1 mg1Var) {
        this.a = mg1Var;
    }

    @Override
    public final void f(int i, View view) {
        int i2;
        int i3;
        int i4;
        boolean z = view instanceof ig1;
        mg1 mg1Var = this.a;
        if (z) {
            ig1 ig1Var = (ig1) view;
            g1d g1dVar = ig1Var.w;
            if (g1dVar != null && !ig1Var.r) {
                if (g1dVar.editable && mg1Var.y == 0) {
                    mg1Var.b.E0(0);
                    mg1Var.l0(true);
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mg1Var.getResourceProvider(), mg1Var.getParentActivity());
                if (g1dVar.active) {
                    i2 = 2131743113;
                } else {
                    i2 = 2131743120;
                }
                String M0 = ki6.M0(i2, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                if (g1dVar.active) {
                    i3 = 2131743111;
                } else {
                    i3 = 2131743118;
                }
                zeVar.X = ki6.M0(i3, null);
                if (g1dVar.active) {
                    i4 = 2131748967;
                } else {
                    i4 = 2131744909;
                }
                alertDialog$Builder.j(ki6.M0(i4, null), new no(this, g1dVar, i, view, (byte) 2));
                alertDialog$Builder.g(ki6.M0(2131752532, null), new pn0((byte) 22));
                alertDialog$Builder.o();
            }
        } else if (view instanceof gg1) {
            mg1Var.l0(true);
        }
    }
}
