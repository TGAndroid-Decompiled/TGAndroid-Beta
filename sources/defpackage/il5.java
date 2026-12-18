package defpackage;

import android.graphics.RenderNode;
import android.view.View;
import android.view.ViewGroup;
public final class il5 extends el5 {
    public final ll5 h;

    public il5(ll5 ll5Var) {
        this.h = ll5Var;
        this.e = -1;
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        dl5 dl5Var = new dl5(viewGroup.getContext());
        dl5Var.setPadding(cm.M(22.0f), 0, cm.M(22.0f), 0);
        cl5 cl5Var = new cl5(dl5Var);
        ll5 ll5Var = this.h;
        View view = ll5Var.a1;
        RenderNode renderNode = ll5Var.Y0;
        float f = ll5Var.Z0;
        dl5 dl5Var2 = cl5Var.v;
        dl5Var2.K = view;
        dl5Var2.I = renderNode;
        dl5Var2.J = f;
        dl5Var2.setDelegate(ll5Var.c1);
        return cl5Var;
    }
}
