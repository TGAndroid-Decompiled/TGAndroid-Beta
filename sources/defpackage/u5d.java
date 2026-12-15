package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class u5d extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        v5d v5dVar = (v5d) view;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) kicVar.H;
        v5dVar.getClass();
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null) {
            TLRPC.WebDocument webDocument = tonconnectmanifest.icon;
            if (webDocument != null) {
                v5dVar.b.q(vt5.p(p8d.c(webDocument)), "28_28", null, tonconnectsession.manifest);
            }
            v5dVar.c.setText(tonconnectsession.manifest.name);
            v5dVar.d.setText(bm.K0(tonconnectsession.manifest.url, false));
        }
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new v5d(context, cybVar);
    }
}
