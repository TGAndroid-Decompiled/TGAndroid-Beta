package defpackage;

import android.graphics.RenderNode;
import android.view.View;
import android.view.ViewGroup;
public final class og5 extends kg5 {
    public final rg5 h;

    public og5(rg5 rg5Var) {
        this.h = rg5Var;
        this.e = -1;
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        jg5 jg5Var = new jg5(viewGroup.getContext());
        jg5Var.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
        ig5 ig5Var = new ig5(jg5Var);
        rg5 rg5Var = this.h;
        View view = rg5Var.X0;
        RenderNode renderNode = rg5Var.V0;
        float f = rg5Var.W0;
        jg5 jg5Var2 = ig5Var.v;
        jg5Var2.H = view;
        jg5Var2.F = renderNode;
        jg5Var2.G = f;
        jg5Var2.setDelegate(rg5Var.Z0);
        return ig5Var;
    }
}
