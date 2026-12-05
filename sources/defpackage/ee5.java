package defpackage;

import android.graphics.RenderNode;
import android.view.View;
import android.view.ViewGroup;
public final class ee5 extends ae5 {
    public final he5 h;

    public ee5(he5 he5Var) {
        this.h = he5Var;
        this.e = -1;
    }

    @Override
    public final ue9 x(ViewGroup viewGroup, int i) {
        zd5 zd5Var = new zd5(viewGroup.getContext());
        zd5Var.setPadding(pl.M(22.0f), 0, pl.M(22.0f), 0);
        yd5 yd5Var = new yd5(zd5Var);
        he5 he5Var = this.h;
        View view = he5Var.X0;
        RenderNode renderNode = he5Var.V0;
        float f = he5Var.W0;
        zd5 zd5Var2 = yd5Var.v;
        zd5Var2.H = view;
        zd5Var2.F = renderNode;
        zd5Var2.G = f;
        zd5Var2.setDelegate(he5Var.Z0);
        return yd5Var;
    }
}
