package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ra1 extends xkc {
    public static final int b = 0;

    static {
        xkc.h(new xkc());
    }

    @Override
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        String lowerCase;
        sa1 sa1Var = (sa1) view;
        TLRPC.Chat chat = (TLRPC.Chat) ykcVar.H;
        View.OnClickListener onClickListener = ykcVar.E;
        sa1Var.c = chat;
        w69 w69Var = sa1Var.b;
        w69Var.setTag(Long.valueOf(chat.id));
        if (bf2.T(chat) && !chat.megagroup) {
            if (!bf2.t0(chat)) {
                lowerCase = wi6.M0(2131752290, null).toLowerCase();
            } else {
                lowerCase = wi6.M0(2131752279, null).toLowerCase();
            }
        } else if (chat.has_geo) {
            lowerCase = wi6.M0(2131748311, null);
        } else if (!bf2.t0(chat)) {
            lowerCase = wi6.M0(2131748310, null).toLowerCase();
        } else {
            lowerCase = wi6.M0(2131748307, null).toLowerCase();
        }
        sa1Var.a.x(chat, null, null, lowerCase, false, false);
        w69Var.setOnClickListener(onClickListener);
    }

    @Override
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        return new sa1(context);
    }
}
