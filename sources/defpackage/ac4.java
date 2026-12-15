package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ac4 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        bc4 bc4Var = (bc4) view;
        bc4Var.a((TLRPC.StickerSetCovered) kicVar.H, z, kicVar.u, false);
        bc4Var.f.a(kicVar.u, false);
        bc4Var.setAddOnClickListener(kicVar.E);
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new bc4(context, cybVar);
    }
}
