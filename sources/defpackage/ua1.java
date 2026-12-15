package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ua1 extends fic {
    public static final int b = 0;

    static {
        fic.h(new fic());
    }

    @Override
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        String lowerCase;
        va1 va1Var = (va1) view;
        TLRPC.Chat chat = (TLRPC.Chat) gicVar.H;
        View.OnClickListener onClickListener = gicVar.E;
        va1Var.c = chat;
        z49 z49Var = va1Var.b;
        z49Var.setTag(Long.valueOf(chat.id));
        if (bf2.T(chat) && !chat.megagroup) {
            if (!bf2.t0(chat)) {
                lowerCase = hi6.M0(2131752293, null).toLowerCase();
            } else {
                lowerCase = hi6.M0(2131752282, null).toLowerCase();
            }
        } else if (chat.has_geo) {
            lowerCase = hi6.M0(2131748360, null);
        } else if (!bf2.t0(chat)) {
            lowerCase = hi6.M0(2131748359, null).toLowerCase();
        } else {
            lowerCase = hi6.M0(2131748356, null).toLowerCase();
        }
        va1Var.a.z(chat, null, null, lowerCase, false, false);
        z49Var.setOnClickListener(onClickListener);
    }

    @Override
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new va1(context);
    }
}
