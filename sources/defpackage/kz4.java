package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class kz4 extends edc {
    public static final int b = 0;

    static {
        edc.h(new edc());
    }

    @Override
    public final void b(View view, fdc fdcVar, boolean z, oec oecVar, tec tecVar) {
        z7a z7aVar = (z7a) view;
        TLRPC.Chat chat = (TLRPC.Chat) fdcVar.H;
        z7aVar.h(chat.participants_count, chat);
        z7aVar.setDivider(z);
    }

    @Override
    public final View d(Context context, tb9 tb9Var, int i, ysb ysbVar) {
        z7a z7aVar = new z7a(context, false, false, ysbVar, false);
        z7aVar.setCellBackgroundVisible(false);
        return z7aVar;
    }
}
