package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class h0d extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        i0d i0dVar = (i0d) view;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) cdcVar.H;
        i0dVar.getClass();
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null) {
            TLRPC.WebDocument webDocument = tonconnectmanifest.icon;
            if (webDocument != null) {
                i0dVar.b.q(iq5.p(y2d.c(webDocument)), "28_28", null, tonconnectsession.manifest);
            }
            i0dVar.c.setText(tonconnectsession.manifest.name);
            i0dVar.d.setText(gl.K0(tonconnectsession.manifest.url, false));
        }
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new i0d(context, vsbVar);
    }
}
