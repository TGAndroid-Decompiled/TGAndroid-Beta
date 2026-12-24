package defpackage;

import android.graphics.RenderNode;
import android.view.View;
import android.view.ViewGroup;
public final class ah5 extends wg5 {
    public final dh5 h;

    public ah5(dh5 dh5Var) {
        this.h = dh5Var;
        this.e = -1;
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        vg5 vg5Var = new vg5(viewGroup.getContext());
        vg5Var.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
        ug5 ug5Var = new ug5(vg5Var);
        dh5 dh5Var = this.h;
        View view = dh5Var.X0;
        RenderNode renderNode = dh5Var.V0;
        float f = dh5Var.W0;
        vg5 vg5Var2 = ug5Var.v;
        vg5Var2.H = view;
        vg5Var2.F = renderNode;
        vg5Var2.G = f;
        vg5Var2.setDelegate(dh5Var.Z0);
        return ug5Var;
    }
}
