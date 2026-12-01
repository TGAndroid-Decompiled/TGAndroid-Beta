package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ia4 extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        ja4 ja4Var = (ja4) view;
        ja4Var.a((TLRPC.StickerSetCovered) hdcVar.H, z, hdcVar.u, false);
        ja4Var.f.a(hdcVar.u, false);
        ja4Var.setAddOnClickListener(hdcVar.E);
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new ja4(context, atbVar);
    }
}
