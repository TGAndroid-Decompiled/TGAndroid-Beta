package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ua1 extends hic {
    public static final int b = 0;

    static {
        hic.h(new hic());
    }

    @Override
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        String lowerCase;
        va1 va1Var = (va1) view;
        TLRPC.Chat chat = (TLRPC.Chat) iicVar.H;
        View.OnClickListener onClickListener = iicVar.E;
        va1Var.c = chat;
        a59 a59Var = va1Var.b;
        a59Var.setTag(Long.valueOf(chat.id));
        if (bf2.T(chat) && !chat.megagroup) {
            if (!bf2.t0(chat)) {
                lowerCase = ii6.M0(2131752293, null).toLowerCase();
            } else {
                lowerCase = ii6.M0(2131752282, null).toLowerCase();
            }
        } else if (chat.has_geo) {
            lowerCase = ii6.M0(2131748360, null);
        } else if (!bf2.t0(chat)) {
            lowerCase = ii6.M0(2131748359, null).toLowerCase();
        } else {
            lowerCase = ii6.M0(2131748356, null).toLowerCase();
        }
        va1Var.a.z(chat, null, null, lowerCase, false, false);
        a59Var.setOnClickListener(onClickListener);
    }

    @Override
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        return new va1(context);
    }
}
