package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class b9d extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        c9d c9dVar = (c9d) view;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) ykcVar.H;
        c9dVar.getClass();
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null) {
            TLRPC.WebDocument webDocument = tonconnectmanifest.icon;
            if (webDocument != null) {
                c9dVar.b.q(gu5.p(vbd.c(webDocument)), "28_28", null, tonconnectsession.manifest);
            }
            c9dVar.c.setText(tonconnectsession.manifest.name);
            c9dVar.d.setText(bm.L0(tonconnectsession.manifest.url, false));
        }
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new c9d(context, k0cVar);
    }
}
