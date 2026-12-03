package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class g05 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        p8a p8aVar = (p8a) view;
        p8aVar.setUser((TLRPC.User) cecVar.H);
        p8aVar.c(cecVar.e, false);
        p8aVar.setDivider(z);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        p8a p8aVar = new p8a(context, false, true, stbVar, false);
        p8aVar.setCellBackgroundVisible(false);
        return p8aVar;
    }
}
