package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class j3a implements fd, v99 {
    public final f5a a;

    public j3a(f5a f5aVar) {
        this.a = f5aVar;
    }

    @Override
    public final void e() {
        this.a.l();
    }

    @Override
    public final void u(id idVar, int i) {
        f5a f5aVar = this.a;
        int i2 = f5aVar.W;
        ConnectionsManager.getInstance(i2).sendRequest(new TL_account.clearRecentEmojiStatuses(), null);
        qu6 d0 = qu6.d0(i2);
        ArrayList[] arrayListArr = d0.F0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        d0.E0[0] = 0;
        d0.getMessagesStorage().a.c(new pr6(d0, (byte) 9));
        ArrayList arrayList2 = arrayListArr[0];
        f5aVar.B(false, true, true);
    }
}
