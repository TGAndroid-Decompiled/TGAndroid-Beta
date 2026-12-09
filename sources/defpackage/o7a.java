package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class o7a implements vd, ke9 {
    public final m9a a;

    public o7a(m9a m9aVar) {
        this.a = m9aVar;
    }

    @Override
    public final void e() {
        this.a.l();
    }

    @Override
    public final void m(de deVar, int i) {
        m9a m9aVar = this.a;
        int i2 = m9aVar.W;
        ConnectionsManager.getInstance(i2).sendRequest(new TL_account.clearRecentEmojiStatuses(), null);
        dy6 d0 = dy6.d0(i2);
        ArrayList[] arrayListArr = d0.F0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        d0.E0[0] = 0;
        d0.getMessagesStorage().a.b(new cv6(d0, (byte) 9));
        ArrayList arrayList2 = arrayListArr[0];
        m9aVar.B(false, true, true);
    }
}
