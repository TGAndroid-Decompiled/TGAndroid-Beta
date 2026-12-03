package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class b5a implements md, ob9 {
    public final x6a a;

    public b5a(x6a x6aVar) {
        this.a = x6aVar;
    }

    @Override
    public final void e() {
        this.a.l();
    }

    @Override
    public final void n(pd pdVar, int i) {
        x6a x6aVar = this.a;
        int i2 = x6aVar.W;
        ConnectionsManager.getInstance(i2).sendRequest(new TL_account.clearRecentEmojiStatuses(), null);
        gw6 d0 = gw6.d0(i2);
        ArrayList[] arrayListArr = d0.F0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        d0.E0[0] = 0;
        d0.getMessagesStorage().a.c(new ft6(d0, (byte) 9));
        ArrayList arrayList2 = arrayListArr[0];
        x6aVar.B(false, true, true);
    }
}
