package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class cgd extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        dgd dgdVar = (dgd) view;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) zqcVar.H;
        dgdVar.getClass();
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null) {
            TLRPC.WebDocument webDocument = tonconnectmanifest.icon;
            if (webDocument != null) {
                dgdVar.b.q(qy5.p(vid.c(webDocument)), "28_28", null, tonconnectsession.manifest);
            }
            dgdVar.c.setText(tonconnectsession.manifest.name);
            dgdVar.d.setText(cm.K0(tonconnectsession.manifest.url, false));
        }
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new dgd(context, f6cVar);
    }
}
