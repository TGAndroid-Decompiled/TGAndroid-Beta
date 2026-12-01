package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class jz4 extends bdc {
    public static final int b = 0;

    static {
        bdc.h(new bdc());
    }

    @Override
    public final void b(View view, cdc cdcVar, boolean z, lec lecVar, qec qecVar) {
        w7a w7aVar = (w7a) view;
        TLRPC.Chat chat = (TLRPC.Chat) cdcVar.H;
        w7aVar.h(chat.participants_count, chat);
        w7aVar.setDivider(z);
    }

    @Override
    public final View d(Context context, qb9 qb9Var, int i, vsb vsbVar) {
        w7a w7aVar = new w7a(context, false, false, vsbVar, false);
        w7aVar.setCellBackgroundVisible(false);
        return w7aVar;
    }
}
