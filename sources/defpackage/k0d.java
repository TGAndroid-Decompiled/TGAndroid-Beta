package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class k0d extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        l0d l0dVar = (l0d) view;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) fdcVar.H;
        l0dVar.getClass();
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null) {
            TLRPC.WebDocument webDocument = tonconnectmanifest.icon;
            if (webDocument != null) {
                l0dVar.b.q(jq5.p(b3d.c(webDocument)), "28_28", null, tonconnectsession.manifest);
            }
            l0dVar.c.setText(tonconnectsession.manifest.name);
            l0dVar.d.setText(gl.K0(tonconnectsession.manifest.url, false));
        }
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new l0d(context, ysbVar);
    }
}
