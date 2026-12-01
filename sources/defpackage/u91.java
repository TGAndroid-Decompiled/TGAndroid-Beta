package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class u91 extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        String lowerCase;
        v91 v91Var = (v91) view;
        TLRPC.Chat chat = (TLRPC.Chat) fdcVar.H;
        View.OnClickListener onClickListener = fdcVar.E;
        v91Var.c = chat;
        m09 m09Var = v91Var.b;
        m09Var.setTag(Long.valueOf(chat.id));
        if (ae2.T(chat) && !chat.megagroup) {
            if (!ae2.t0(chat)) {
                lowerCase = ve6.M0(2131752291, null).toLowerCase();
            } else {
                lowerCase = ve6.M0(2131752280, null).toLowerCase();
            }
        } else if (chat.has_geo) {
            lowerCase = ve6.M0(2131748388, null);
        } else if (!ae2.t0(chat)) {
            lowerCase = ve6.M0(2131748387, null).toLowerCase();
        } else {
            lowerCase = ve6.M0(2131748384, null).toLowerCase();
        }
        v91Var.a.y(chat, null, null, lowerCase, false, false);
        m09Var.setOnClickListener(onClickListener);
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        return new v91(context);
    }
}
