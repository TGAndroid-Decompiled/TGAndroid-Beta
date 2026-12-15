package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class q25 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        zba zbaVar = (zba) view;
        zbaVar.setUser((TLRPC.User) zhcVar.H);
        CharSequence charSequence = zhcVar.n;
        if (charSequence != null) {
            zbaVar.setSubtitle(charSequence);
            zbaVar.setSubtitleColorKey(vxb.l5);
        }
        zbaVar.setOptions(zhcVar.E);
        zbaVar.setDivider(z);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        zba zbaVar = new zba(context, false, false, rxbVar, false);
        zbaVar.setCellBackgroundVisible(false);
        return zbaVar;
    }
}
