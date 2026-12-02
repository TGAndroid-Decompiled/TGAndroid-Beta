package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class n03 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        g8a g8aVar = (g8a) view;
        g8aVar.w = (TLRPC.TL_help_country) cecVar.H;
        g8aVar.f();
        g8aVar.setDivider(z);
        g8aVar.c(cecVar.e, false);
    }

    @Override
    public final boolean c(cec cecVar, cec cecVar2) {
        return cecVar.J(cecVar2);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        g8a g8aVar = new g8a(context, stbVar);
        g8aVar.setBackground(null);
        return g8aVar;
    }

    @Override
    public final boolean e(cec cecVar, cec cecVar2) {
        return cecVar.K(cecVar2);
    }
}
