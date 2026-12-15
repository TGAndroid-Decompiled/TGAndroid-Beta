package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class q5d extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        r5d r5dVar = (r5d) view;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) gicVar.H;
        r5dVar.getClass();
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null) {
            TLRPC.WebDocument webDocument = tonconnectmanifest.icon;
            if (webDocument != null) {
                r5dVar.b.q(st5.p(k8d.c(webDocument)), "28_28", null, tonconnectsession.manifest);
            }
            r5dVar.c.setText(tonconnectsession.manifest.name);
            r5dVar.d.setText(bm.K0(tonconnectsession.manifest.url, false));
        }
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new r5d(context, yxbVar);
    }
}
