package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class lb1 extends yqc {
    public static final int b = 0;

    static {
        yqc.h(new yqc());
    }

    @Override
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        String lowerCase;
        mb1 mb1Var = (mb1) view;
        TLRPC.Chat chat = (TLRPC.Chat) zqcVar.H;
        View.OnClickListener onClickListener = zqcVar.E;
        mb1Var.c = chat;
        ub9 ub9Var = mb1Var.b;
        ub9Var.setTag(Long.valueOf(chat.id));
        if (dg2.T(chat) && !chat.megagroup) {
            if (!dg2.t0(chat)) {
                lowerCase = on6.M0(2131752293, null).toLowerCase();
            } else {
                lowerCase = on6.M0(2131752282, null).toLowerCase();
            }
        } else if (chat.has_geo) {
            lowerCase = on6.M0(2131748324, null);
        } else if (!dg2.t0(chat)) {
            lowerCase = on6.M0(2131748323, null).toLowerCase();
        } else {
            lowerCase = on6.M0(2131748320, null).toLowerCase();
        }
        mb1Var.a.x(chat, null, null, lowerCase, false, false);
        ub9Var.setOnClickListener(onClickListener);
    }

    @Override
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        return new mb1(context);
    }
}
