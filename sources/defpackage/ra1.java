package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ra1 extends fgc {
    public static final int b = 0;

    static {
        fgc.h(new fgc());
    }

    @Override
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        String lowerCase;
        sa1 sa1Var = (sa1) view;
        TLRPC.Chat chat = (TLRPC.Chat) ggcVar.H;
        View.OnClickListener onClickListener = ggcVar.E;
        sa1Var.c = chat;
        u39 u39Var = sa1Var.b;
        u39Var.setTag(Long.valueOf(chat.id));
        if (ve2.T(chat) && !chat.megagroup) {
            if (!ve2.t0(chat)) {
                lowerCase = jh6.M0(2131752293, null).toLowerCase();
            } else {
                lowerCase = jh6.M0(2131752282, null).toLowerCase();
            }
        } else if (chat.has_geo) {
            lowerCase = jh6.M0(2131748369, null);
        } else if (!ve2.t0(chat)) {
            lowerCase = jh6.M0(2131748368, null).toLowerCase();
        } else {
            lowerCase = jh6.M0(2131748365, null).toLowerCase();
        }
        sa1Var.a.x(chat, null, null, lowerCase, false, false);
        u39Var.setOnClickListener(onClickListener);
    }

    @Override
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        return new sa1(context);
    }
}
