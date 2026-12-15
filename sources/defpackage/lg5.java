package defpackage;

import android.graphics.RenderNode;
import android.view.View;
import android.view.ViewGroup;
public final class lg5 extends hg5 {
    public final og5 h;

    public lg5(og5 og5Var) {
        this.h = og5Var;
        this.e = -1;
    }

    @Override
    public final eh9 x(ViewGroup viewGroup, int i) {
        gg5 gg5Var = new gg5(viewGroup.getContext());
        gg5Var.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
        fg5 fg5Var = new fg5(gg5Var);
        og5 og5Var = this.h;
        View view = og5Var.X0;
        RenderNode renderNode = og5Var.V0;
        float f = og5Var.W0;
        gg5 gg5Var2 = fg5Var.v;
        gg5Var2.H = view;
        gg5Var2.F = renderNode;
        gg5Var2.G = f;
        gg5Var2.setDelegate(og5Var.Z0);
        return fg5Var;
    }
}
