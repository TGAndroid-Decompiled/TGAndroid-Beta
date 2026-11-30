package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class c2a implements ed, p89 {
    public final y3a a;

    public c2a(y3a y3aVar) {
        this.a = y3aVar;
    }

    @Override
    public final void f() {
        this.a.l();
    }

    @Override
    public final void w(hd hdVar, int i) {
        y3a y3aVar = this.a;
        int i2 = y3aVar.W;
        ConnectionsManager.getInstance(i2).sendRequest(new TL_account.clearRecentEmojiStatuses(), null);
        ot6 d0 = ot6.d0(i2);
        ArrayList[] arrayListArr = d0.F0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        d0.E0[0] = 0;
        d0.getMessagesStorage().a.c(new mq6(d0, (byte) 9));
        ArrayList arrayList2 = arrayListArr[0];
        y3aVar.B(false, true, true);
    }
}
