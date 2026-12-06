package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class gb4 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        hb4 hb4Var = (hb4) view;
        hb4Var.a((TLRPC.StickerSetCovered) yfcVar.H, z, yfcVar.u, false);
        hb4Var.f.a(yfcVar.u, false);
        hb4Var.setAddOnClickListener(yfcVar.E);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new hb4(context, nvbVar);
    }
}
