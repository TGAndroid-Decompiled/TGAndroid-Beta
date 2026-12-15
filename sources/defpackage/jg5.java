package defpackage;

import android.graphics.RenderNode;
import android.view.View;
import android.view.ViewGroup;
public final class jg5 extends fg5 {
    public final mg5 h;

    public jg5(mg5 mg5Var) {
        this.h = mg5Var;
        this.e = -1;
    }

    @Override
    public final bh9 x(ViewGroup viewGroup, int i) {
        eg5 eg5Var = new eg5(viewGroup.getContext());
        eg5Var.setPadding(bm.M(22.0f), 0, bm.M(22.0f), 0);
        dg5 dg5Var = new dg5(eg5Var);
        mg5 mg5Var = this.h;
        View view = mg5Var.X0;
        RenderNode renderNode = mg5Var.V0;
        float f = mg5Var.W0;
        eg5 eg5Var2 = dg5Var.v;
        eg5Var2.H = view;
        eg5Var2.F = renderNode;
        eg5Var2.G = f;
        eg5Var2.setDelegate(mg5Var.Z0);
        return dg5Var;
    }
}
