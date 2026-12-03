package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ha1 extends bec {
    public static final int b = 0;

    static {
        bec.h(new bec());
    }

    @Override
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        String lowerCase;
        ia1 ia1Var = (ia1) view;
        TLRPC.Chat chat = (TLRPC.Chat) cecVar.H;
        View.OnClickListener onClickListener = cecVar.E;
        ia1Var.c = chat;
        e19 e19Var = ia1Var.b;
        e19Var.setTag(Long.valueOf(chat.id));
        if (oe2.T(chat) && !chat.megagroup) {
            if (!oe2.t0(chat)) {
                lowerCase = qf6.M0(2131752291, null).toLowerCase();
            } else {
                lowerCase = qf6.M0(2131752280, null).toLowerCase();
            }
        } else if (chat.has_geo) {
            lowerCase = qf6.M0(2131748385, null);
        } else if (!oe2.t0(chat)) {
            lowerCase = qf6.M0(2131748384, null).toLowerCase();
        } else {
            lowerCase = qf6.M0(2131748381, null).toLowerCase();
        }
        ia1Var.a.y(chat, null, null, lowerCase, false, false);
        e19Var.setOnClickListener(onClickListener);
    }

    @Override
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        return new ia1(context);
    }
}
