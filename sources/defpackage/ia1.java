package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ia1 extends dbc {
    public static final int b = 0;

    static {
        dbc.h(new dbc());
    }

    @Override
    public final void b(View view, ebc ebcVar, boolean z, ncc nccVar, scc sccVar) {
        String lowerCase;
        ja1 ja1Var = (ja1) view;
        TLRPC.Chat chat = (TLRPC.Chat) ebcVar.H;
        View.OnClickListener onClickListener = ebcVar.E;
        ja1Var.c = chat;
        jy8 jy8Var = ja1Var.b;
        jy8Var.setTag(Long.valueOf(chat.id));
        if (de2.T(chat) && !chat.megagroup) {
            if (!de2.t0(chat)) {
                lowerCase = nd6.M0(2131752267, null).toLowerCase();
            } else {
                lowerCase = nd6.M0(2131752256, null).toLowerCase();
            }
        } else if (chat.has_geo) {
            lowerCase = nd6.M0(2131748364, null);
        } else if (!de2.t0(chat)) {
            lowerCase = nd6.M0(2131748363, null).toLowerCase();
        } else {
            lowerCase = nd6.M0(2131748360, null).toLowerCase();
        }
        ja1Var.a.z(chat, null, null, lowerCase, false, false);
        jy8Var.setOnClickListener(onClickListener);
    }

    @Override
    public final View d(Context context, u99 u99Var, int i, wqb wqbVar) {
        return new ja1(context);
    }
}
