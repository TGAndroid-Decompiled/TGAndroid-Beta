package defpackage;

import android.content.Context;
import android.view.View;
public final class u3a extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        ((w3a) view).d((nn0) htcVar.H, (t3a) htcVar.I, htcVar.s);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        w3a w3aVar = new w3a(context, h8cVar);
        w3aVar.setBackground(new iy9(l8c.u0(l8c.X5, h8cVar)));
        return w3aVar;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
