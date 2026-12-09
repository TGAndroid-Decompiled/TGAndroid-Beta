package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class c25 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        cba cbaVar = (cba) view;
        cbaVar.setUser((TLRPC.User) sgcVar.H);
        CharSequence charSequence = sgcVar.n;
        if (charSequence != null) {
            cbaVar.setSubtitle(charSequence);
            cbaVar.setSubtitleColorKey(nwb.r5);
        }
        cbaVar.setOptions(sgcVar.E);
        cbaVar.setDivider(z);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        cba cbaVar = new cba(context, false, false, iwbVar, false);
        cbaVar.setCellBackgroundVisible(false);
        return cbaVar;
    }
}
