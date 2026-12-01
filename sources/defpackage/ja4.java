package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ja4 extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        ka4 ka4Var = (ka4) view;
        ka4Var.a((TLRPC.StickerSetCovered) fdcVar.H, z, fdcVar.u, false);
        ka4Var.f.a(fdcVar.u, false);
        ka4Var.setAddOnClickListener(fdcVar.E);
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new ka4(context, ysbVar);
    }
}
