package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_account_clearRecentEmojiStatuses;
public final class naa implements vd, eh9 {
    public final jca a;

    public naa(jca jcaVar) {
        this.a = jcaVar;
    }

    @Override
    public final void d() {
        this.a.k();
    }

    @Override
    public final void u(de deVar, int i) {
        jca jcaVar = this.a;
        int i2 = jcaVar.W;
        ConnectionsManager.getInstance(i2).sendRequest(new TLMethod_account_clearRecentEmojiStatuses(), null);
        uz6 e0 = uz6.e0(i2);
        ArrayList[] arrayListArr = e0.F0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        e0.E0[0] = 0;
        e0.getMessagesStorage().a.b(new tw6(e0, (byte) 9));
        ArrayList arrayList2 = arrayListArr[0];
        jcaVar.A(false, true, true);
    }
}
