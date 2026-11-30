package defpackage;

import android.graphics.RenderNode;
import android.view.View;
import android.view.ViewGroup;
public final class dc5 extends zb5 {
    public final gc5 h;

    public dc5(gc5 gc5Var) {
        this.h = gc5Var;
        this.e = -1;
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        yb5 yb5Var = new yb5(viewGroup.getContext());
        yb5Var.setPadding(hl.M(22.0f), 0, hl.M(22.0f), 0);
        xb5 xb5Var = new xb5(yb5Var);
        gc5 gc5Var = this.h;
        View view = gc5Var.X0;
        RenderNode renderNode = gc5Var.V0;
        float f = gc5Var.W0;
        yb5 yb5Var2 = xb5Var.v;
        yb5Var2.H = view;
        yb5Var2.F = renderNode;
        yb5Var2.G = f;
        yb5Var2.setDelegate(gc5Var.Z0);
        return xb5Var;
    }
}
