package defpackage;

import android.content.Context;
import android.view.View;
public final class tm6 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        ((um6) view).set((wm6) htcVar.H);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new um6(context);
    }

    @Override
    public final boolean e(htc htcVar, htc htcVar2) {
        if (htcVar.H == htcVar2.H) {
            return true;
        }
        return false;
    }
}
