package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class hhd extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        ihd ihdVar = (ihd) view;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) yrcVar.H;
        ihdVar.getClass();
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null) {
            TLRPC.WebDocument webDocument = tonconnectmanifest.icon;
            if (webDocument != null) {
                ihdVar.b.q(tz5.p(bkd.c(webDocument)), "28_28", null, tonconnectsession.manifest);
            }
            ihdVar.c.setText(tonconnectsession.manifest.name);
            ihdVar.d.setText(cn.L0(tonconnectsession.manifest.url, false));
        }
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new ihd(context, z6cVar);
    }
}
