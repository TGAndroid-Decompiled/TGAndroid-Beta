package defpackage;

import android.graphics.RenderNode;
import android.view.View;
import android.view.ViewGroup;
public final class of5 extends kf5 {
    public final rf5 h;

    public of5(rf5 rf5Var) {
        this.h = rf5Var;
        this.e = -1;
    }

    @Override
    public final ig9 x(ViewGroup viewGroup, int i) {
        jf5 jf5Var = new jf5(viewGroup.getContext());
        jf5Var.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
        if5 if5Var = new if5(jf5Var);
        rf5 rf5Var = this.h;
        View view = rf5Var.X0;
        RenderNode renderNode = rf5Var.V0;
        float f = rf5Var.W0;
        jf5 jf5Var2 = if5Var.v;
        jf5Var2.H = view;
        jf5Var2.F = renderNode;
        jf5Var2.G = f;
        jf5Var2.setDelegate(rf5Var.Z0);
        return if5Var;
    }
}
