package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class h13 extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        tba tbaVar = (tba) view;
        tbaVar.w = (TLRPC.TL_help_country) gicVar.H;
        tbaVar.f();
        tbaVar.setDivider(z);
        tbaVar.c(gicVar.e, false);
    }

    @Override
    public final boolean c(gic gicVar, gic gicVar2) {
        return gicVar.K(gicVar2);
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        tba tbaVar = new tba(context, yxbVar);
        tbaVar.setBackground(null);
        return tbaVar;
    }

    @Override
    public final boolean e(gic gicVar, gic gicVar2) {
        return gicVar.L(gicVar2);
    }
}
