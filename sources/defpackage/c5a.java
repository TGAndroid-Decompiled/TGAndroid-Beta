package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class c5a implements nd, pb9 {
    public final y6a a;

    public c5a(y6a y6aVar) {
        this.a = y6aVar;
    }

    @Override
    public final void e() {
        this.a.l();
    }

    @Override
    public final void n(qd qdVar, int i) {
        y6a y6aVar = this.a;
        int i2 = y6aVar.W;
        ConnectionsManager.getInstance(i2).sendRequest(new TL_account.clearRecentEmojiStatuses(), null);
        iw6 d0 = iw6.d0(i2);
        ArrayList[] arrayListArr = d0.F0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        d0.E0[0] = 0;
        d0.getMessagesStorage().a.b(new ht6(d0, (byte) 9));
        ArrayList arrayList2 = arrayListArr[0];
        y6aVar.B(false, true, true);
    }
}
