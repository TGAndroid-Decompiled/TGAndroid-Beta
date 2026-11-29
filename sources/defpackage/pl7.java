package defpackage;

import android.content.Context;
import android.view.View;
public final class pl7 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        ql7 ql7Var = (ql7) view;
        ql7Var.a(ebcVar.d, ebcVar.A, (zab) ebcVar.H);
        ql7Var.b(ebcVar.e, false);
        boolean z2 = ebcVar.f;
        if (ql7Var.h != z2) {
            ql7Var.h = z2;
            ql7Var.G.a(z2);
            ql7Var.invalidate();
        }
        ql7Var.setOnCheckboxClick(ebcVar.E);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new ql7(context, wqbVar);
    }
}
