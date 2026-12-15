package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ua1 extends jic {
    public static final int b = 0;

    static {
        jic.h(new jic());
    }

    @Override
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        String lowerCase;
        va1 va1Var = (va1) view;
        TLRPC.Chat chat = (TLRPC.Chat) kicVar.H;
        View.OnClickListener onClickListener = kicVar.E;
        va1Var.c = chat;
        c59 c59Var = va1Var.b;
        c59Var.setTag(Long.valueOf(chat.id));
        if (bf2.T(chat) && !chat.megagroup) {
            if (!bf2.t0(chat)) {
                lowerCase = ki6.M0(2131752293, null).toLowerCase();
            } else {
                lowerCase = ki6.M0(2131752282, null).toLowerCase();
            }
        } else if (chat.has_geo) {
            lowerCase = ki6.M0(2131748360, null);
        } else if (!bf2.t0(chat)) {
            lowerCase = ki6.M0(2131748359, null).toLowerCase();
        } else {
            lowerCase = ki6.M0(2131748356, null).toLowerCase();
        }
        va1Var.a.z(chat, null, null, lowerCase, false, false);
        c59Var.setOnClickListener(onClickListener);
    }

    @Override
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new va1(context);
    }
}
