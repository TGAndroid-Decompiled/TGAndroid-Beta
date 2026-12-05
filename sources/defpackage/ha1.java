package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ha1 extends qfc {
    public static final int b = 0;

    static {
        qfc.h(new qfc());
    }

    @Override
    public final void b(View view, rfc rfcVar, boolean z, ahc ahcVar, fhc fhcVar) {
        String lowerCase;
        ia1 ia1Var = (ia1) view;
        TLRPC.Chat chat = (TLRPC.Chat) rfcVar.H;
        View.OnClickListener onClickListener = rfcVar.E;
        ia1Var.c = chat;
        l29 l29Var = ia1Var.b;
        l29Var.setTag(Long.valueOf(chat.id));
        if (ne2.T(chat) && !chat.megagroup) {
            if (!ne2.t0(chat)) {
                lowerCase = ag6.M0(2131752291, null).toLowerCase();
            } else {
                lowerCase = ag6.M0(2131752280, null).toLowerCase();
            }
        } else if (chat.has_geo) {
            lowerCase = ag6.M0(2131748385, null);
        } else if (!ne2.t0(chat)) {
            lowerCase = ag6.M0(2131748384, null).toLowerCase();
        } else {
            lowerCase = ag6.M0(2131748381, null).toLowerCase();
        }
        ia1Var.a.x(chat, null, null, lowerCase, false, false);
        l29Var.setOnClickListener(onClickListener);
    }

    @Override
    public final View d(Context context, td9 td9Var, int i, hvb hvbVar) {
        return new ia1(context);
    }
}
