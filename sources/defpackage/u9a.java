package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class u9a implements re, gg9 {
    public final qba a;

    public u9a(qba qbaVar) {
        this.a = qbaVar;
    }

    @Override
    public final void c() {
        this.a.k();
    }

    @Override
    public final void u(ze zeVar, int i) {
        qba qbaVar = this.a;
        int i2 = qbaVar.c0;
        ConnectionsManager.getInstance(i2).sendRequest(new TLMethod<>(), null);
        zz6 e0 = zz6.e0(i2);
        ArrayList[] arrayListArr = e0.I0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        e0.H0[0] = 0;
        e0.getMessagesStorage().a.b(new mz6(e0, (byte) 8));
        ArrayList arrayList2 = arrayListArr[0];
        qbaVar.A(false, true, true);
    }
}
