package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;
public final class t05 extends xfc {
    public static final int b = 0;

    static {
        xfc.h(new xfc());
    }

    @Override
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        haa haaVar = (haa) view;
        TLRPC.Chat chat = (TLRPC.Chat) yfcVar.H;
        haaVar.h(chat.participants_count, chat);
        haaVar.setDivider(z);
    }

    @Override
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        haa haaVar = new haa(context, false, false, nvbVar, false);
        haaVar.setCellBackgroundVisible(false);
        return haaVar;
    }
}
