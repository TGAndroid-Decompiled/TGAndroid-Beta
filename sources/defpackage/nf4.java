package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class nf4 extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        of4 of4Var = (of4) view;
        of4Var.a((TLRPC.StickerSetCovered) zqcVar.H, z, zqcVar.u, false);
        of4Var.f.a(zqcVar.u, false);
        of4Var.setAddOnClickListener(zqcVar.E);
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new of4(context, f6cVar);
    }
}
