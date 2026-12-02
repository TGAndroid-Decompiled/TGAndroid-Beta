package defpackage;

import android.graphics.RenderNode;
import android.view.View;
import android.view.ViewGroup;
public final class vd5 extends rd5 {
    public final yd5 h;

    public vd5(yd5 yd5Var) {
        this.h = yd5Var;
        this.e = -1;
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        qd5 qd5Var = new qd5(viewGroup.getContext());
        qd5Var.setPadding(ol.M(22.0f), 0, ol.M(22.0f), 0);
        pd5 pd5Var = new pd5(qd5Var);
        yd5 yd5Var = this.h;
        View view = yd5Var.X0;
        RenderNode renderNode = yd5Var.V0;
        float f = yd5Var.W0;
        qd5 qd5Var2 = pd5Var.v;
        qd5Var2.H = view;
        qd5Var2.F = renderNode;
        qd5Var2.G = f;
        qd5Var2.setDelegate(yd5Var.Z0);
        return pd5Var;
    }
}
