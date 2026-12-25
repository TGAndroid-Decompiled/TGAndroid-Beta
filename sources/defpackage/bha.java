package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_account_clearRecentEmojiStatuses;
public final class bha implements we, ym9 {
    public final xia a;

    public bha(xia xiaVar) {
        this.a = xiaVar;
    }

    @Override
    public final void e() {
        this.a.k();
    }

    @Override
    public final void y(ef efVar, int i) {
        xia xiaVar = this.a;
        int i2 = xiaVar.c0;
        ConnectionsManager.getInstance(i2).sendRequest(new TLMethod_account_clearRecentEmojiStatuses(), null);
        i57 e0 = i57.e0(i2);
        ArrayList[] arrayListArr = e0.I0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        e0.H0[0] = 0;
        e0.getMessagesStorage().a.b(new i27(e0, (byte) 9));
        ArrayList arrayList2 = arrayListArr[0];
        xiaVar.A(false, true, true);
    }
}
