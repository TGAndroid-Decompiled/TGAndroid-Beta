package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tlgen.TLMethod_account_clearRecentEmojiStatuses;
public final class bia implements we, yn9 {
    public final xja a;

    public bia(xja xjaVar) {
        this.a = xjaVar;
    }

    @Override
    public final void e() {
        this.a.k();
    }

    @Override
    public final void y(ef efVar, int i) {
        xja xjaVar = this.a;
        int i2 = xjaVar.c0;
        ConnectionsManager.getInstance(i2).sendRequest(new TLMethod_account_clearRecentEmojiStatuses(), null);
        x57 e0 = x57.e0(i2);
        ArrayList[] arrayListArr = e0.I0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        e0.H0[0] = 0;
        e0.getMessagesStorage().a.b(new w27(e0, (byte) 9));
        ArrayList arrayList2 = arrayListArr[0];
        xjaVar.A(false, true, true);
    }
}
