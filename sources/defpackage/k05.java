package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class k05 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        p8a p8aVar = (p8a) view;
        p8aVar.setUser((TLRPC.User) cecVar.H);
        CharSequence charSequence = cecVar.n;
        if (charSequence != null) {
            p8aVar.setSubtitle(charSequence);
            p8aVar.setSubtitleColorKey(wtb.r5);
        }
        p8aVar.setOptions(cecVar.E);
        p8aVar.setDivider(z);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        p8a p8aVar = new p8a(context, false, false, stbVar, false);
        p8aVar.setCellBackgroundVisible(false);
        return p8aVar;
    }
}
