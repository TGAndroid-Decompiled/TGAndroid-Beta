package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class kc1 extends gtc {
    public static final int b = 0;

    static {
        gtc.h(new gtc());
    }

    @Override
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        String lowerCase;
        lc1 lc1Var = (lc1) view;
        TLRPC.Chat chat = (TLRPC.Chat) htcVar.H;
        View.OnClickListener onClickListener = htcVar.E;
        lc1Var.c = chat;
        md9 md9Var = lc1Var.b;
        md9Var.setTag(Long.valueOf(chat.id));
        if (hh2.T(chat) && !chat.megagroup) {
            if (!hh2.t0(chat)) {
                lowerCase = xo6.M0(2131752258, null).toLowerCase();
            } else {
                lowerCase = xo6.M0(2131752247, null).toLowerCase();
            }
        } else if (chat.has_geo) {
            lowerCase = xo6.M0(2131748278, null);
        } else if (!hh2.t0(chat)) {
            lowerCase = xo6.M0(2131748277, null).toLowerCase();
        } else {
            lowerCase = xo6.M0(2131748274, null).toLowerCase();
        }
        lc1Var.a.v(chat, null, null, lowerCase, false, false);
        md9Var.setOnClickListener(onClickListener);
    }

    @Override
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        return new lc1(context);
    }
}
