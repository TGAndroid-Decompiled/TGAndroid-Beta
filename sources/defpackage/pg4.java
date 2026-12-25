package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class pg4 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        qg4 qg4Var = (qg4) view;
        qg4Var.a((TLRPC.StickerSetCovered) yrcVar.H, z, yrcVar.u, false);
        qg4Var.f.a(yrcVar.u, false);
        qg4Var.setAddOnClickListener(yrcVar.E);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new qg4(context, z6cVar);
    }
}
