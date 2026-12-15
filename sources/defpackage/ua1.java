package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ua1 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        String lowerCase;
        va1 va1Var = (va1) view;
        TLRPC.Chat chat = (TLRPC.Chat) zhcVar.H;
        View.OnClickListener onClickListener = zhcVar.E;
        va1Var.c = chat;
        w49 w49Var = va1Var.b;
        w49Var.setTag(Long.valueOf(chat.id));
        if (bf2.T(chat) && !chat.megagroup) {
            if (!bf2.t0(chat)) {
                lowerCase = fi6.M0(2131752293, null).toLowerCase();
            } else {
                lowerCase = fi6.M0(2131752282, null).toLowerCase();
            }
        } else if (chat.has_geo) {
            lowerCase = fi6.M0(2131748360, null);
        } else if (!bf2.t0(chat)) {
            lowerCase = fi6.M0(2131748359, null).toLowerCase();
        } else {
            lowerCase = fi6.M0(2131748356, null).toLowerCase();
        }
        va1Var.a.z(chat, null, null, lowerCase, false, false);
        w49Var.setOnClickListener(onClickListener);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new va1(context);
    }
}
