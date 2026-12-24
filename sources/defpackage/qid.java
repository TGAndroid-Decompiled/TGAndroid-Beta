package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class qid extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        rid ridVar = (rid) view;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) htcVar.H;
        ridVar.getClass();
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null) {
            TLRPC.WebDocument webDocument = tonconnectmanifest.icon;
            if (webDocument != null) {
                ridVar.b.q(xz5.p(kld.c(webDocument)), "28_28", null, tonconnectsession.manifest);
            }
            ridVar.c.setText(tonconnectsession.manifest.name);
            ridVar.d.setText(cn.L0(tonconnectsession.manifest.url, false));
        }
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new rid(context, h8cVar);
    }
}
