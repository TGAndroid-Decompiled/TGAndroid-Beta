package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class i05 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        o8a o8aVar = (o8a) view;
        o8aVar.setUser((TLRPC.User) becVar.H);
        CharSequence charSequence = becVar.n;
        if (charSequence != null) {
            o8aVar.setSubtitle(charSequence);
            o8aVar.setSubtitleColorKey(wtb.r5);
        }
        o8aVar.setOptions(becVar.E);
        o8aVar.setDivider(z);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        o8a o8aVar = new o8a(context, false, false, rtbVar, false);
        o8aVar.setCellBackgroundVisible(false);
        return o8aVar;
    }
}
