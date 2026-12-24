package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class rg4 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        sg4 sg4Var = (sg4) view;
        sg4Var.a((TLRPC.StickerSetCovered) htcVar.H, z, htcVar.u, false);
        sg4Var.f.a(htcVar.u, false);
        sg4Var.setAddOnClickListener(htcVar.E);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new sg4(context, h8cVar);
    }
}
