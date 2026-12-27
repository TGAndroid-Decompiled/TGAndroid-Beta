package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ec1 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        String lowerCase;
        fc1 fc1Var = (fc1) view;
        TLRPC.Chat chat = (TLRPC.Chat) lceVar.H;
        View.OnClickListener onClickListener = lceVar.E;
        fc1Var.c = chat;
        id9 id9Var = fc1Var.b;
        id9Var.setTag(Long.valueOf(chat.id));
        if (yg2.T(chat) && !chat.megagroup) {
            if (!yg2.t0(chat)) {
                lowerCase = qo6.M0(2131752258, null).toLowerCase();
            } else {
                lowerCase = qo6.M0(2131752247, null).toLowerCase();
            }
        } else if (chat.has_geo) {
            lowerCase = qo6.M0(2131748281, null);
        } else if (!yg2.t0(chat)) {
            lowerCase = qo6.M0(2131748280, null).toLowerCase();
        } else {
            lowerCase = qo6.M0(2131748277, null).toLowerCase();
        }
        fc1Var.a.t(chat, null, null, lowerCase, false, false);
        id9Var.setOnClickListener(onClickListener);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        return new fc1(context);
    }
}
