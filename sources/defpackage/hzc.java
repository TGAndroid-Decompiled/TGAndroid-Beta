package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class hzc extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        izc izcVar = (izc) view;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) accVar.H;
        izcVar.getClass();
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null) {
            TLRPC.WebDocument webDocument = tonconnectmanifest.icon;
            if (webDocument != null) {
                izcVar.b.q(mp5.p(y1d.c(webDocument)), "28_28", null, tonconnectsession.manifest);
            }
            izcVar.c.setText(tonconnectsession.manifest.name);
            izcVar.d.setText(hl.K0(tonconnectsession.manifest.url, false));
        }
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new izc(context, trbVar);
    }
}
