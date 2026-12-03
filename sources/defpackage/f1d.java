package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class f1d extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        g1d g1dVar = (g1d) view;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) becVar.H;
        g1dVar.getClass();
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null) {
            TLRPC.WebDocument webDocument = tonconnectmanifest.icon;
            if (webDocument != null) {
                g1dVar.b.q(cr5.p(a4d.c(webDocument)), "28_28", null, tonconnectsession.manifest);
            }
            g1dVar.c.setText(tonconnectsession.manifest.name);
            g1dVar.d.setText(ol.K0(tonconnectsession.manifest.url, false));
        }
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new g1d(context, rtbVar);
    }
}
