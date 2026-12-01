package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class oz4 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        w7a w7aVar = (w7a) view;
        w7aVar.setUser((TLRPC.User) cdcVar.H);
        CharSequence charSequence = cdcVar.n;
        if (charSequence != null) {
            w7aVar.setSubtitle(charSequence);
            w7aVar.setSubtitleColorKey(zsb.r5);
        }
        w7aVar.setOptions(cdcVar.E);
        w7aVar.setDivider(z);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        w7a w7aVar = new w7a(context, false, false, vsbVar, false);
        w7aVar.setCellBackgroundVisible(false);
        return w7aVar;
    }
}
