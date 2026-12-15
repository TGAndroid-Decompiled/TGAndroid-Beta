package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class h13 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        wba wbaVar = (wba) view;
        wbaVar.w = (TLRPC.TL_help_country) kicVar.H;
        wbaVar.f();
        wbaVar.setDivider(z);
        wbaVar.c(kicVar.e, false);
    }

    @Override
    public final boolean c(kic kicVar, kic kicVar2) {
        return kicVar.K(kicVar2);
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        wba wbaVar = new wba(context, cybVar);
        wbaVar.setBackground(null);
        return wbaVar;
    }

    @Override
    public final boolean e(kic kicVar, kic kicVar2) {
        return kicVar.L(kicVar2);
    }
}
