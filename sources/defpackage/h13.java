package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class h13 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        uba ubaVar = (uba) view;
        ubaVar.w = (TLRPC.TL_help_country) iicVar.H;
        ubaVar.f();
        ubaVar.setDivider(z);
        ubaVar.c(iicVar.e, false);
    }

    @Override
    public final boolean c(iic iicVar, iic iicVar2) {
        return iicVar.K(iicVar2);
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        uba ubaVar = new uba(context, aybVar);
        ubaVar.setBackground(null);
        return ubaVar;
    }

    @Override
    public final boolean e(iic iicVar, iic iicVar2) {
        return iicVar.L(iicVar2);
    }
}
