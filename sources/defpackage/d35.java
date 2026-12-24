package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class d35 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        aea aeaVar = (aea) view;
        aeaVar.setUser((TLRPC.User) ykcVar.H);
        CharSequence charSequence = ykcVar.n;
        if (charSequence != null) {
            aeaVar.setSubtitle(charSequence);
            aeaVar.setSubtitleColorKey(p0c.l5);
        }
        aeaVar.setOptions(ykcVar.E);
        aeaVar.setDivider(z);
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        aea aeaVar = new aea(context, false, false, k0cVar, false);
        aeaVar.setCellBackgroundVisible(false);
        return aeaVar;
    }
}
