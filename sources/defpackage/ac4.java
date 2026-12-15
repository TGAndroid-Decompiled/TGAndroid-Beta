package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ac4 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        bc4 bc4Var = (bc4) view;
        bc4Var.a((TLRPC.StickerSetCovered) iicVar.H, z, iicVar.u, false);
        bc4Var.f.a(iicVar.u, false);
        bc4Var.setAddOnClickListener(iicVar.E);
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new bc4(context, aybVar);
    }
}
