package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class f85 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        rla rlaVar = (rla) view;
        rlaVar.setUser((TLRPC.User) htcVar.H);
        CharSequence charSequence = htcVar.n;
        if (charSequence != null) {
            rlaVar.setSubtitle(charSequence);
            rlaVar.setSubtitleColorKey(l8c.l5);
        }
        rlaVar.setOptions(htcVar.E);
        rlaVar.setDivider(z);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        rla rlaVar = new rla(context, false, false, h8cVar, false);
        rlaVar.setCellBackgroundVisible(false);
        return rlaVar;
    }
}
