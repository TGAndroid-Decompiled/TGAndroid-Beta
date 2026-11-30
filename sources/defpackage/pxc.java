package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class pxc extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        qxc qxcVar = (qxc) view;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) tacVar.H;
        qxcVar.getClass();
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null) {
            TLRPC.WebDocument webDocument = tonconnectmanifest.icon;
            if (webDocument != null) {
                qxcVar.b.q(io5.p(g0d.c(webDocument)), "28_28", null, tonconnectsession.manifest);
            }
            qxcVar.c.setText(tonconnectsession.manifest.name);
            qxcVar.d.setText(gl.K0(tonconnectsession.manifest.url, false));
        }
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new qxc(context, kqbVar);
    }
}
