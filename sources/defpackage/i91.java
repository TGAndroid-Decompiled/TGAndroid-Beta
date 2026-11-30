package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class i91 extends sac {
    public static final int b = 0;

    static {
        sac.h(new sac());
    }

    @Override
    public final void b(View view, tac tacVar, boolean z, ccc cccVar, hcc hccVar) {
        String lowerCase;
        j91 j91Var = (j91) view;
        TLRPC.Chat chat = (TLRPC.Chat) tacVar.H;
        View.OnClickListener onClickListener = tacVar.E;
        j91Var.c = chat;
        ay8 ay8Var = j91Var.b;
        ay8Var.setTag(Long.valueOf(chat.id));
        if (fd2.T(chat) && !chat.megagroup) {
            if (!fd2.t0(chat)) {
                lowerCase = sc6.M0(2131752291, null).toLowerCase();
            } else {
                lowerCase = sc6.M0(2131752280, null).toLowerCase();
            }
        } else if (chat.has_geo) {
            lowerCase = sc6.M0(2131748388, null);
        } else if (!fd2.t0(chat)) {
            lowerCase = sc6.M0(2131748387, null).toLowerCase();
        } else {
            lowerCase = sc6.M0(2131748384, null).toLowerCase();
        }
        j91Var.a.C(chat, null, null, lowerCase, false, false);
        ay8Var.setOnClickListener(onClickListener);
    }

    @Override
    public final View d(Context context, l99 l99Var, int i, kqb kqbVar) {
        return new j91(context);
    }
}
