package defpackage;

import android.graphics.RenderNode;
import android.view.View;
import android.view.ViewGroup;
public final class ke5 extends ge5 {
    public final ne5 h;

    public ke5(ne5 ne5Var) {
        this.h = ne5Var;
        this.e = -1;
    }

    @Override
    public final ef9 x(ViewGroup viewGroup, int i) {
        fe5 fe5Var = new fe5(viewGroup.getContext());
        fe5Var.setPadding(ul.M(22.0f), 0, ul.M(22.0f), 0);
        ee5 ee5Var = new ee5(fe5Var);
        ne5 ne5Var = this.h;
        View view = ne5Var.X0;
        RenderNode renderNode = ne5Var.V0;
        float f = ne5Var.W0;
        fe5 fe5Var2 = ee5Var.v;
        fe5Var2.H = view;
        fe5Var2.F = renderNode;
        fe5Var2.G = f;
        fe5Var2.setDelegate(ne5Var.Z0);
        return ee5Var;
    }
}
