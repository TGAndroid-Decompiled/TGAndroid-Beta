package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class g33 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        ala alaVar = (ala) view;
        alaVar.w = (TLRPC.TL_help_country) lceVar.H;
        alaVar.f();
        alaVar.setDivider(z);
        alaVar.c(lceVar.e, false);
    }

    @Override
    public final boolean c(lce lceVar, lce lceVar2) {
        return lceVar.K(lceVar2);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        ala alaVar = new ala(context, krdVar);
        alaVar.setBackground(null);
        return alaVar;
    }

    @Override
    public final boolean e(lce lceVar, lce lceVar2) {
        return lceVar.L(lceVar2);
    }
}
