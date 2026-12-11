package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class jb4 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        kb4 kb4Var = (kb4) view;
        kb4Var.a((TLRPC.StickerSetCovered) ggcVar.H, z, ggcVar.u, false);
        kb4Var.f.a(ggcVar.u, false);
        kb4Var.setAddOnClickListener(ggcVar.E);
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new kb4(context, ewbVar);
    }
}
