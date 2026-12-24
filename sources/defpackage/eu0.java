package defpackage;

import android.content.Context;
import android.view.View;
public final class eu0 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        fu0 fu0Var = (fu0) view;
        zpc zpcVar = (zpc) htcVar.H;
        fu0Var.a.setText(zpcVar.b);
        fu0Var.b.setText(zpcVar.c);
        if (fu0Var.c != z) {
            fu0Var.invalidate();
        }
        fu0Var.c = z;
        fu0Var.setWillNotDraw(!z);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new fu0(context);
    }
}
