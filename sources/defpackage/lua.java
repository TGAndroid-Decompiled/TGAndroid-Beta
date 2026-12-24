package defpackage;

import android.content.Context;
import android.view.View;
public final class lua extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        ((mua) view).set(htcVar.A);
    }

    @Override
    public final boolean c(htc htcVar, htc htcVar2) {
        if (htcVar.A == htcVar2.A) {
            return true;
        }
        return false;
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new mua(context, h8cVar);
    }

    @Override
    public final boolean e(htc htcVar, htc htcVar2) {
        if (htcVar.d == htcVar2.d) {
            return true;
        }
        return false;
    }
}
