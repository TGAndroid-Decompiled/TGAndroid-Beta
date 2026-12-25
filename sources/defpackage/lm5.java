package defpackage;

import android.graphics.RenderNode;
import android.view.View;
import android.view.ViewGroup;
public final class lm5 extends hm5 {
    public final om5 h;

    public lm5(om5 om5Var) {
        this.h = om5Var;
        this.e = -1;
    }

    @Override
    public final vo9 x(ViewGroup viewGroup, int i) {
        gm5 gm5Var = new gm5(viewGroup.getContext());
        gm5Var.setPadding(cn.M(22.0f), 0, cn.M(22.0f), 0);
        fm5 fm5Var = new fm5(gm5Var);
        om5 om5Var = this.h;
        View view = om5Var.a1;
        RenderNode renderNode = om5Var.Y0;
        float f = om5Var.Z0;
        gm5 gm5Var2 = fm5Var.v;
        gm5Var2.K = view;
        gm5Var2.I = renderNode;
        gm5Var2.J = f;
        gm5Var2.setDelegate(om5Var.c1);
        return fm5Var;
    }
}
