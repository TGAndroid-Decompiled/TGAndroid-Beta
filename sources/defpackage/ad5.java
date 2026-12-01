package defpackage;

import android.graphics.RenderNode;
import android.view.View;
import android.view.ViewGroup;
public final class ad5 extends wc5 {
    public final dd5 h;

    public ad5(dd5 dd5Var) {
        this.h = dd5Var;
        this.e = -1;
    }

    @Override
    public final zc9 x(ViewGroup viewGroup, int i) {
        vc5 vc5Var = new vc5(viewGroup.getContext());
        vc5Var.setPadding(gl.M(22.0f), 0, gl.M(22.0f), 0);
        uc5 uc5Var = new uc5(vc5Var);
        dd5 dd5Var = this.h;
        View view = dd5Var.X0;
        RenderNode renderNode = dd5Var.V0;
        float f = dd5Var.W0;
        vc5 vc5Var2 = uc5Var.v;
        vc5Var2.H = view;
        vc5Var2.F = renderNode;
        vc5Var2.G = f;
        vc5Var2.setDelegate(dd5Var.Z0);
        return uc5Var;
    }
}
