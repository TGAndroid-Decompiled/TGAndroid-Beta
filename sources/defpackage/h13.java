package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class h13 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        qba qbaVar = (qba) view;
        qbaVar.w = (TLRPC.TL_help_country) zhcVar.H;
        qbaVar.f();
        qbaVar.setDivider(z);
        qbaVar.c(zhcVar.e, false);
    }

    @Override
    public final boolean c(zhc zhcVar, zhc zhcVar2) {
        return zhcVar.K(zhcVar2);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        qba qbaVar = new qba(context, rxbVar);
        qbaVar.setBackground(null);
        return qbaVar;
    }

    @Override
    public final boolean e(zhc zhcVar, zhc zhcVar2) {
        return zhcVar.L(zhcVar2);
    }
}
