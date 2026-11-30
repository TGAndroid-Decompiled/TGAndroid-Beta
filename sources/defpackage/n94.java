package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class n94 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        o94 o94Var = (o94) view;
        o94Var.a((TLRPC.StickerSetCovered) accVar.H, z, accVar.u, false);
        o94Var.f.a(accVar.u, false);
        o94Var.setAddOnClickListener(accVar.E);
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new o94(context, trbVar);
    }
}
