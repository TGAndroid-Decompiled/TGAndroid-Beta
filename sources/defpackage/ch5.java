package defpackage;

import android.graphics.RenderNode;
import android.view.View;
import android.view.ViewGroup;
public final class ch5 extends yg5 {
    public final fh5 h;

    public ch5(fh5 fh5Var) {
        this.h = fh5Var;
        this.e = -1;
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        xg5 xg5Var = new xg5(viewGroup.getContext());
        xg5Var.setPadding(nm.M(22.0f), 0, nm.M(22.0f), 0);
        wg5 wg5Var = new wg5(xg5Var);
        fh5 fh5Var = this.h;
        View view = fh5Var.a1;
        RenderNode renderNode = fh5Var.Y0;
        float f = fh5Var.Z0;
        xg5 xg5Var2 = wg5Var.v;
        xg5Var2.K = view;
        xg5Var2.I = renderNode;
        xg5Var2.J = f;
        xg5Var2.setDelegate(fh5Var.c1);
        return wg5Var;
    }
}
