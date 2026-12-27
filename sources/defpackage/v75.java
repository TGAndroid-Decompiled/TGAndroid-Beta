package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class v75 extends kce {
    public static final int b = 0;

    static {
        kce.h(new kce());
    }

    @Override
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        jla jlaVar = (jla) view;
        TLRPC.Chat chat = (TLRPC.Chat) lceVar.H;
        jlaVar.h(chat.participants_count, chat);
        jlaVar.setDivider(z);
    }

    @Override
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        jla jlaVar = new jla(context, false, false, krdVar, false);
        jlaVar.setCellBackgroundVisible(false);
        return jlaVar;
    }
}
