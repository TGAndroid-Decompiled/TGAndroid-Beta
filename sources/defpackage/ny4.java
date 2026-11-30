package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class ny4 extends zbc {
    public static final int b = 0;

    static {
        zbc.h(new zbc());
    }

    @Override
    public final void b(View view, acc accVar, boolean z, jdc jdcVar, odc odcVar) {
        w6a w6aVar = (w6a) view;
        TLRPC.Chat chat = (TLRPC.Chat) accVar.H;
        w6aVar.h(chat.participants_count, chat);
        w6aVar.setDivider(z);
    }

    @Override
    public final View d(Context context, ra9 ra9Var, int i, trb trbVar) {
        w6a w6aVar = new w6a(context, false, false, trbVar, false);
        w6aVar.setCellBackgroundVisible(false);
        return w6aVar;
    }
}
