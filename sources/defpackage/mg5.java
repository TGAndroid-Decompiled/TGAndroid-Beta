package defpackage;

import android.graphics.RenderNode;
import android.view.View;
import android.view.ViewGroup;
public final class mg5 extends ig5 {
    public final pg5 h;

    public mg5(pg5 pg5Var) {
        this.h = pg5Var;
        this.e = -1;
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        hg5 hg5Var = new hg5(viewGroup.getContext());
        hg5Var.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
        gg5 gg5Var = new gg5(hg5Var);
        pg5 pg5Var = this.h;
        View view = pg5Var.X0;
        RenderNode renderNode = pg5Var.V0;
        float f = pg5Var.W0;
        hg5 hg5Var2 = gg5Var.v;
        hg5Var2.H = view;
        hg5Var2.F = renderNode;
        hg5Var2.G = f;
        hg5Var2.setDelegate(pg5Var.Z0);
        return gg5Var;
    }
}
