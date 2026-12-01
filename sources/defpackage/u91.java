package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class u91 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        String lowerCase;
        v91 v91Var = (v91) view;
        TLRPC.Chat chat = (TLRPC.Chat) cdcVar.H;
        View.OnClickListener onClickListener = cdcVar.E;
        v91Var.c = chat;
        j09 j09Var = v91Var.b;
        j09Var.setTag(Long.valueOf(chat.id));
        if (ae2.T(chat) && !chat.megagroup) {
            if (!ae2.t0(chat)) {
                lowerCase = ue6.M0(2131752291, null).toLowerCase();
            } else {
                lowerCase = ue6.M0(2131752280, null).toLowerCase();
            }
        } else if (chat.has_geo) {
            lowerCase = ue6.M0(2131748388, null);
        } else if (!ae2.t0(chat)) {
            lowerCase = ue6.M0(2131748387, null).toLowerCase();
        } else {
            lowerCase = ue6.M0(2131748384, null).toLowerCase();
        }
        v91Var.a.y(chat, null, null, lowerCase, false, false);
        j09Var.setOnClickListener(onClickListener);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        return new v91(context);
    }
}
