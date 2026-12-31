package defpackage;

import android.content.Context;
import android.view.View;
public final class f4a extends m5a {
    public final View U;
    public final nxc V;
    public final g4a W;

    public f4a(g4a g4aVar, Context context, g5a g5aVar, View view, z4a z4aVar, wue wueVar, View view2, nxc nxcVar) {
        super(g4aVar.e, context, g5aVar, view, z4aVar, wueVar);
        this.W = g4aVar;
        this.U = view2;
        this.V = nxcVar;
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        this.W.e.b1 = null;
    }
}
