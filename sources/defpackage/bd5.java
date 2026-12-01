package defpackage;

import android.graphics.RenderNode;
import android.view.View;
import android.view.ViewGroup;
public final class bd5 extends xc5 {
    public final ed5 h;

    public bd5(ed5 ed5Var) {
        this.h = ed5Var;
        this.e = -1;
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        wc5 wc5Var = new wc5(viewGroup.getContext());
        wc5Var.setPadding(gl.M(22.0f), 0, gl.M(22.0f), 0);
        vc5 vc5Var = new vc5(wc5Var);
        ed5 ed5Var = this.h;
        View view = ed5Var.X0;
        RenderNode renderNode = ed5Var.V0;
        float f = ed5Var.W0;
        wc5 wc5Var2 = vc5Var.v;
        wc5Var2.H = view;
        wc5Var2.F = renderNode;
        wc5Var2.G = f;
        wc5Var2.setDelegate(ed5Var.Z0);
        return vc5Var;
    }
}
