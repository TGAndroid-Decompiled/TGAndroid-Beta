package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ic1 extends xrc {
    public static final int b = 0;

    static {
        xrc.h(new xrc());
    }

    @Override
    public final void b(View view, yrc yrcVar, boolean z, jtc jtcVar, ptc ptcVar) {
        String lowerCase;
        jc1 jc1Var = (jc1) view;
        TLRPC.Chat chat = (TLRPC.Chat) yrcVar.H;
        View.OnClickListener onClickListener = yrcVar.E;
        jc1Var.c = chat;
        mc9 mc9Var = jc1Var.b;
        mc9Var.setTag(Long.valueOf(chat.id));
        if (fh2.T(chat) && !chat.megagroup) {
            if (!fh2.t0(chat)) {
                lowerCase = uo6.M0(2131752258, null).toLowerCase();
            } else {
                lowerCase = uo6.M0(2131752247, null).toLowerCase();
            }
        } else if (chat.has_geo) {
            lowerCase = uo6.M0(2131748281, null);
        } else if (!fh2.t0(chat)) {
            lowerCase = uo6.M0(2131748280, null).toLowerCase();
        } else {
            lowerCase = uo6.M0(2131748277, null).toLowerCase();
        }
        jc1Var.a.v(chat, null, null, lowerCase, false, false);
        mc9Var.setOnClickListener(onClickListener);
    }

    @Override
    public final View d(Context context, un9 un9Var, int i, z6c z6cVar) {
        return new jc1(context);
    }
}
