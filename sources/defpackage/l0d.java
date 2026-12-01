package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class l0d extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        m0d m0dVar = (m0d) view;
        TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) hdcVar.H;
        m0dVar.getClass();
        TL_wallet.tonConnectManifest tonconnectmanifest = tonconnectsession.manifest;
        if (tonconnectmanifest != null) {
            TLRPC.WebDocument webDocument = tonconnectmanifest.icon;
            if (webDocument != null) {
                m0dVar.b.q(iq5.p(c3d.c(webDocument)), "28_28", null, tonconnectsession.manifest);
            }
            m0dVar.c.setText(tonconnectsession.manifest.name);
            m0dVar.d.setText(gl.K0(tonconnectsession.manifest.url, false));
        }
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new m0d(context, atbVar);
    }
}
