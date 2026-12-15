package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
public final class m8a implements vd, df9 {
    public final jaa a;

    public m8a(jaa jaaVar) {
        this.a = jaaVar;
    }

    @Override
    public final void e() {
        this.a.l();
    }

    @Override
    public final void o(de deVar, int i) {
        jaa jaaVar = this.a;
        int i2 = jaaVar.W;
        ConnectionsManager.getInstance(i2).sendRequest(new TL_account.clearRecentEmojiStatuses(), null);
        my6 d0 = my6.d0(i2);
        ArrayList[] arrayListArr = d0.F0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        d0.E0[0] = 0;
        d0.getMessagesStorage().a.b(new lv6(d0, (byte) 9));
        ArrayList arrayList2 = arrayListArr[0];
        jaaVar.B(false, true, true);
    }
}
