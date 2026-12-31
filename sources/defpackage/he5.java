package defpackage;

import android.graphics.RenderNode;
import android.view.View;
import android.view.ViewGroup;
public final class he5 extends de5 {
    public final ke5 h;

    public he5(ke5 ke5Var) {
        this.h = ke5Var;
        this.e = -1;
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        ce5 ce5Var = new ce5(viewGroup.getContext());
        ce5Var.setPadding(pm.M(22.0f), 0, pm.M(22.0f), 0);
        be5 be5Var = new be5(ce5Var);
        ke5 ke5Var = this.h;
        View view = ke5Var.a1;
        RenderNode renderNode = ke5Var.Y0;
        float f = ke5Var.Z0;
        ce5 ce5Var2 = be5Var.v;
        ce5Var2.K = view;
        ce5Var2.I = renderNode;
        ce5Var2.J = f;
        ce5Var2.setDelegate(ke5Var.c1);
        return be5Var;
    }
}
