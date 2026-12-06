package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ma1 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        String lowerCase;
        na1 na1Var = (na1) view;
        TLRPC.Chat chat = (TLRPC.Chat) yfcVar.H;
        View.OnClickListener onClickListener = yfcVar.E;
        na1Var.c = chat;
        u29 u29Var = na1Var.b;
        u29Var.setTag(Long.valueOf(chat.id));
        if (se2.T(chat) && !chat.megagroup) {
            if (!se2.t0(chat)) {
                lowerCase = fg6.M0(2131752292, null).toLowerCase();
            } else {
                lowerCase = fg6.M0(2131752281, null).toLowerCase();
            }
        } else if (chat.has_geo) {
            lowerCase = fg6.M0(2131748386, null);
        } else if (!se2.t0(chat)) {
            lowerCase = fg6.M0(2131748385, null).toLowerCase();
        } else {
            lowerCase = fg6.M0(2131748382, null).toLowerCase();
        }
        na1Var.a.z(chat, null, null, lowerCase, false, false);
        u29Var.setOnClickListener(onClickListener);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        return new na1(context);
    }
}
