package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class o33 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        ila ilaVar = (ila) view;
        ilaVar.w = (TLRPC.TL_help_country) htcVar.H;
        ilaVar.f();
        ilaVar.setDivider(z);
        ilaVar.c(htcVar.e, false);
    }

    @Override
    public final boolean c(htc htcVar, htc htcVar2) {
        return htcVar.K(htcVar2);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        ila ilaVar = new ila(context, h8cVar);
        ilaVar.setBackground(null);
        return ilaVar;
    }

    @Override
    public final boolean e(htc htcVar, htc htcVar2) {
        return htcVar.L(htcVar2);
    }
}
