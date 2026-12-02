package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class u91 extends gdc {
    public static final int b = 0;

    static {
        gdc.h(new gdc());
    }

    @Override
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        String lowerCase;
        v91 v91Var = (v91) view;
        TLRPC.Chat chat = (TLRPC.Chat) hdcVar.H;
        View.OnClickListener onClickListener = hdcVar.E;
        v91Var.c = chat;
        n09 n09Var = v91Var.b;
        n09Var.setTag(Long.valueOf(chat.id));
        if (ae2.T(chat) && !chat.megagroup) {
            if (!ae2.t0(chat)) {
                lowerCase = ue6.M0(2131752291, null).toLowerCase();
            } else {
                lowerCase = ue6.M0(2131752280, null).toLowerCase();
            }
        } else if (chat.has_geo) {
            lowerCase = ue6.M0(2131748385, null);
        } else if (!ae2.t0(chat)) {
            lowerCase = ue6.M0(2131748384, null).toLowerCase();
        } else {
            lowerCase = ue6.M0(2131748381, null).toLowerCase();
        }
        v91Var.a.y(chat, null, null, lowerCase, false, false);
        n09Var.setOnClickListener(onClickListener);
    }

    @Override
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new v91(context);
    }
}
