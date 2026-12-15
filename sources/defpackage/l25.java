package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class l25 extends yhc {
    public static final int b = 0;

    static {
        yhc.h(new yhc());
    }

    @Override
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        zba zbaVar = (zba) view;
        TLRPC.Chat chat = (TLRPC.Chat) zhcVar.H;
        zbaVar.h(chat.participants_count, chat);
        zbaVar.setDivider(z);
    }

    @Override
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        zba zbaVar = new zba(context, false, false, rxbVar, false);
        zbaVar.setCellBackgroundVisible(false);
        return zbaVar;
    }
}
