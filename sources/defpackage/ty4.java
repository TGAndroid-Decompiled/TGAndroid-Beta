package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ty4 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        w5a w5aVar = (w5a) view;
        w5aVar.setUser((TLRPC.User) ebcVar.H);
        CharSequence charSequence = ebcVar.n;
        if (charSequence != null) {
            w5aVar.setSubtitle(charSequence);
            w5aVar.setSubtitleColorKey(brb.r5);
        }
        w5aVar.setOptions(ebcVar.E);
        w5aVar.setDivider(z);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        w5a w5aVar = new w5a(context, false, false, wqbVar, false);
        w5aVar.setCellBackgroundVisible(false);
        return w5aVar;
    }
}
