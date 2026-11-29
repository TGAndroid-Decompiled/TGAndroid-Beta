package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class k2a implements fe, w89 {
    public final g4a a;

    public k2a(g4a g4aVar) {
        this.a = g4aVar;
    }

    @Override
    public final void f() {
        this.a.l();
    }

    @Override
    public final void v(ie ieVar, int i) {
        g4a g4aVar = this.a;
        int i2 = g4aVar.W;
        ConnectionsManager.getInstance(i2).sendRequest(new TL_account.clearRecentEmojiStatuses(), null);
        iu6 d0 = iu6.d0(i2);
        ArrayList[] arrayListArr = d0.F0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        d0.E0[0] = 0;
        d0.getMessagesStorage().a.c(new gr6(d0, (byte) 9));
        ArrayList arrayList2 = arrayListArr[0];
        g4aVar.B(false, true, true);
    }
}
