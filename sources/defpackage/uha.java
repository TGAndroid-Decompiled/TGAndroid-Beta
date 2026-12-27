package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class uha implements ve, sn9 {
    public final pja a;

    public uha(pja pjaVar) {
        this.a = pjaVar;
    }

    @Override
    public final void f() {
        this.a.k();
    }

    @Override
    public final void o(df dfVar, int i) {
        pja pjaVar = this.a;
        int i2 = pjaVar.c0;
        ConnectionsManager.getInstance(i2).sendRequest(new TLMethod<>(), null);
        q57 e0 = q57.e0(i2);
        ArrayList[] arrayListArr = e0.I0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        e0.H0[0] = 0;
        e0.getMessagesStorage().a.b(new p27(e0, (byte) 8));
        ArrayList arrayList2 = arrayListArr[0];
        pjaVar.A(false, true, true);
    }
}
