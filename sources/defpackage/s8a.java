package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class s8a implements vd, jf9 {
    public final paa a;

    public s8a(paa paaVar) {
        this.a = paaVar;
    }

    @Override
    public final void e() {
        this.a.l();
    }

    @Override
    public final void o(de deVar, int i) {
        paa paaVar = this.a;
        int i2 = paaVar.W;
        ConnectionsManager.getInstance(i2).sendRequest(new TL_account.clearRecentEmojiStatuses(), null);
        sy6 d0 = sy6.d0(i2);
        ArrayList[] arrayListArr = d0.F0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        d0.E0[0] = 0;
        d0.getMessagesStorage().a.b(new rv6(d0, (byte) 9));
        ArrayList arrayList2 = arrayListArr[0];
        paaVar.B(false, true, true);
    }
}
