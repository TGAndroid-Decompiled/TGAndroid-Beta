package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class kb4 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        lb4 lb4Var = (lb4) view;
        lb4Var.a((TLRPC.StickerSetCovered) sgcVar.H, z, sgcVar.u, false);
        lb4Var.f.a(sgcVar.u, false);
        lb4Var.setAddOnClickListener(sgcVar.E);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new lb4(context, iwbVar);
    }
}
