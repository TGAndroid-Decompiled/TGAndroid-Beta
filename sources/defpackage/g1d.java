package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class g1d extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        h1d h1dVar = (h1d) view;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) cecVar.H;
        h1dVar.getClass();
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null) {
            TLRPC.WebDocument webDocument = tonconnectmanifest.icon;
            if (webDocument != null) {
                h1dVar.b.q(er5.p(b4d.c(webDocument)), "28_28", null, tonconnectsession.manifest);
            }
            h1dVar.c.setText(tonconnectsession.manifest.name);
            h1dVar.d.setText(pl.K0(tonconnectsession.manifest.url, false));
        }
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new h1d(context, stbVar);
    }
}
