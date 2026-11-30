package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class i91 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        String lowerCase;
        j91 j91Var = (j91) view;
        TLRPC.Chat chat = (TLRPC.Chat) accVar.H;
        View.OnClickListener onClickListener = accVar.E;
        j91Var.c = chat;
        jz8 jz8Var = j91Var.b;
        jz8Var.setTag(Long.valueOf(chat.id));
        if (gd2.T(chat) && !chat.megagroup) {
            if (!gd2.t0(chat)) {
                lowerCase = xd6.M0(2131752291, null).toLowerCase();
            } else {
                lowerCase = xd6.M0(2131752280, null).toLowerCase();
            }
        } else if (chat.has_geo) {
            lowerCase = xd6.M0(2131748388, null);
        } else if (!gd2.t0(chat)) {
            lowerCase = xd6.M0(2131748387, null).toLowerCase();
        } else {
            lowerCase = xd6.M0(2131748384, null).toLowerCase();
        }
        j91Var.a.z(chat, null, null, lowerCase, false, false);
        jz8Var.setOnClickListener(onClickListener);
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        return new j91(context);
    }
}
