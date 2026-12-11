package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class i7a implements ud, be9 {
    public final e9a a;

    public i7a(e9a e9aVar) {
        this.a = e9aVar;
    }

    @Override
    public final void e() {
        this.a.l();
    }

    @Override
    public final void p(ce ceVar, int i) {
        e9a e9aVar = this.a;
        int i2 = e9aVar.W;
        ConnectionsManager.getInstance(i2).sendRequest(new TL_account.clearRecentEmojiStatuses(), null);
        rx6 d0 = rx6.d0(i2);
        ArrayList[] arrayListArr = d0.F0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        d0.E0[0] = 0;
        d0.getMessagesStorage().a.b(new qu6(d0, (byte) 9));
        ArrayList arrayList2 = arrayListArr[0];
        e9aVar.B(false, true, true);
    }
}
