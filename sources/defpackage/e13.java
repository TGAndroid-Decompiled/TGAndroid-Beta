package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class e13 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        rda rdaVar = (rda) view;
        rdaVar.w = (TLRPC.TL_help_country) ykcVar.H;
        rdaVar.f();
        rdaVar.setDivider(z);
        rdaVar.c(ykcVar.e, false);
    }

    @Override
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.K(ykcVar2);
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        rda rdaVar = new rda(context, k0cVar);
        rdaVar.setBackground(null);
        return rdaVar;
    }

    @Override
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.L(ykcVar2);
    }
}
