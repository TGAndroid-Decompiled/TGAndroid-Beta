package defpackage;

import android.content.Context;
import android.view.View;
public final class hq2 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        view.requestLayout();
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        iq2 iq2Var = new iq2(context, h8cVar, (byte) 0);
        iq2Var.setIsSingleCell(true);
        iq2Var.setViewType(35);
        return iq2Var;
    }

    @Override
    public final boolean e(htc htcVar, htc htcVar2) {
        if (htcVar.d == htcVar2.d) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return false;
    }
}
