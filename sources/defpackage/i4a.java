package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class i4a implements ed, ta9 {
    public final e6a a;

    public i4a(e6a e6aVar) {
        this.a = e6aVar;
    }

    @Override
    public final void e() {
        this.a.l();
    }

    @Override
    public final void r(hd hdVar, int i) {
        e6a e6aVar = this.a;
        int i2 = e6aVar.W;
        ConnectionsManager.getInstance(i2).sendRequest(new TL_account.clearRecentEmojiStatuses(), null);
        nv6 d0 = nv6.d0(i2);
        ArrayList[] arrayListArr = d0.F0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        d0.E0[0] = 0;
        d0.getMessagesStorage().a.c(new ms6(d0, (byte) 9));
        ArrayList arrayList2 = arrayListArr[0];
        e6aVar.B(false, true, true);
    }
}
