package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class n03 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        f8a f8aVar = (f8a) view;
        f8aVar.w = (TLRPC.TL_help_country) becVar.H;
        f8aVar.f();
        f8aVar.setDivider(z);
        f8aVar.c(becVar.e, false);
    }

    @Override
    public final boolean c(bec becVar, bec becVar2) {
        return becVar.J(becVar2);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        f8a f8aVar = new f8a(context, rtbVar);
        f8aVar.setBackground(null);
        return f8aVar;
    }

    @Override
    public final boolean e(bec becVar, bec becVar2) {
        return becVar.K(becVar2);
    }
}
