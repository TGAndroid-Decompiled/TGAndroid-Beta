package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class t25 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        dca dcaVar = (dca) view;
        dcaVar.setUser((TLRPC.User) iicVar.H);
        CharSequence charSequence = iicVar.n;
        if (charSequence != null) {
            dcaVar.setSubtitle(charSequence);
            dcaVar.setSubtitleColorKey(eyb.l5);
        }
        dcaVar.setOptions(iicVar.E);
        dcaVar.setDivider(z);
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        dca dcaVar = new dca(context, false, false, aybVar, false);
        dcaVar.setCellBackgroundVisible(false);
        return dcaVar;
    }
}
