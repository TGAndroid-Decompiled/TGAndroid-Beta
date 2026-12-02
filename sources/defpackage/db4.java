package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class db4 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        eb4 eb4Var = (eb4) view;
        eb4Var.a((TLRPC.StickerSetCovered) cecVar.H, z, cecVar.u, false);
        eb4Var.f.a(cecVar.u, false);
        eb4Var.setAddOnClickListener(cecVar.E);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new eb4(context, stbVar);
    }
}
