package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class oz4 extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        a8a a8aVar = (a8a) view;
        a8aVar.setUser((TLRPC.User) hdcVar.H);
        CharSequence charSequence = hdcVar.n;
        if (charSequence != null) {
            a8aVar.setSubtitle(charSequence);
            a8aVar.setSubtitleColorKey(etb.r5);
        }
        a8aVar.setOptions(hdcVar.E);
        a8aVar.setDivider(z);
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        a8a a8aVar = new a8a(context, false, false, atbVar, false);
        a8aVar.setCellBackgroundVisible(false);
        return a8aVar;
    }
}
