package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ra1 extends rgc {
    public static final int b = 0;

    static {
        rgc.h(new rgc());
    }

    @Override
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        String lowerCase;
        sa1 sa1Var = (sa1) view;
        TLRPC.Chat chat = (TLRPC.Chat) sgcVar.H;
        View.OnClickListener onClickListener = sgcVar.E;
        sa1Var.c = chat;
        f49 f49Var = sa1Var.b;
        f49Var.setTag(Long.valueOf(chat.id));
        if (we2.T(chat) && !chat.megagroup) {
            if (!we2.t0(chat)) {
                lowerCase = kh6.M0(2131752292, null).toLowerCase();
            } else {
                lowerCase = kh6.M0(2131752281, null).toLowerCase();
            }
        } else if (chat.has_geo) {
            lowerCase = kh6.M0(2131748377, null);
        } else if (!we2.t0(chat)) {
            lowerCase = kh6.M0(2131748376, null).toLowerCase();
        } else {
            lowerCase = kh6.M0(2131748373, null).toLowerCase();
        }
        sa1Var.a.x(chat, null, null, lowerCase, false, false);
        f49Var.setOnClickListener(onClickListener);
    }

    @Override
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new sa1(context);
    }
}
