package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class s05 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        w9a w9aVar = (w9a) view;
        w9aVar.setUser((TLRPC.User) rfcVar.H);
        CharSequence charSequence = rfcVar.n;
        if (charSequence != null) {
            w9aVar.setSubtitle(charSequence);
            w9aVar.setSubtitleColorKey(lvb.r5);
        }
        w9aVar.setOptions(rfcVar.E);
        w9aVar.setDivider(z);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        w9a w9aVar = new w9a(context, false, false, hvbVar, false);
        w9aVar.setCellBackgroundVisible(false);
        return w9aVar;
    }
}
