package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ga1 extends aec {
    public static final int b = 0;

    static {
        aec.h(new aec());
    }

    @Override
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        String lowerCase;
        ha1 ha1Var = (ha1) view;
        TLRPC.Chat chat = (TLRPC.Chat) becVar.H;
        View.OnClickListener onClickListener = becVar.E;
        ha1Var.c = chat;
        d19 d19Var = ha1Var.b;
        d19Var.setTag(Long.valueOf(chat.id));
        if (ne2.T(chat) && !chat.megagroup) {
            if (!ne2.t0(chat)) {
                lowerCase = of6.M0(2131752291, null).toLowerCase();
            } else {
                lowerCase = of6.M0(2131752280, null).toLowerCase();
            }
        } else if (chat.has_geo) {
            lowerCase = of6.M0(2131748385, null);
        } else if (!ne2.t0(chat)) {
            lowerCase = of6.M0(2131748384, null).toLowerCase();
        } else {
            lowerCase = of6.M0(2131748381, null).toLowerCase();
        }
        ha1Var.a.y(chat, null, null, lowerCase, false, false);
        d19Var.setOnClickListener(onClickListener);
    }

    @Override
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new ha1(context);
    }
}
