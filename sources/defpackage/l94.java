package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class l94 extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        m94 m94Var = (m94) view;
        m94Var.a((TLRPC.StickerSetCovered) tacVar.H, z, tacVar.u, false);
        m94Var.f.a(tacVar.u, false);
        m94Var.setAddOnClickListener(tacVar.E);
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new m94(context, kqbVar);
    }
}
