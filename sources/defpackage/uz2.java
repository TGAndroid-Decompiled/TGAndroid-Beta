package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class uz2 extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        r7a r7aVar = (r7a) view;
        r7aVar.w = (TLRPC.TL_help_country) hdcVar.H;
        r7aVar.f();
        r7aVar.setDivider(z);
        r7aVar.c(hdcVar.e, false);
    }

    @Override
    public final boolean c(hdc hdcVar, hdc hdcVar2) {
        return hdcVar.J(hdcVar2);
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        r7a r7aVar = new r7a(context, atbVar);
        r7aVar.setBackground(null);
        return r7aVar;
    }

    @Override
    public final boolean e(hdc hdcVar, hdc hdcVar2) {
        return hdcVar.K(hdcVar2);
    }
}
