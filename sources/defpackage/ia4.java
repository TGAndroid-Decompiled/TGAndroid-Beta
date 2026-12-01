package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ia4 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        ja4 ja4Var = (ja4) view;
        ja4Var.a((TLRPC.StickerSetCovered) cdcVar.H, z, cdcVar.u, false);
        ja4Var.f.a(cdcVar.u, false);
        ja4Var.setAddOnClickListener(cdcVar.E);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new ja4(context, vsbVar);
    }
}
