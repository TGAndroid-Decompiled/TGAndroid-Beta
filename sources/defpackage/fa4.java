package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class fa4 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        ga4 ga4Var = (ga4) view;
        ga4Var.a((TLRPC.StickerSetCovered) ebcVar.H, z, ebcVar.u, false);
        ga4Var.f.a(ebcVar.u, false);
        ga4Var.setAddOnClickListener(ebcVar.E);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new ga4(context, wqbVar);
    }
}
