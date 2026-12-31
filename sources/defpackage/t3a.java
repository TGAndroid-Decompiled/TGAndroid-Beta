package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class t3a implements te, va9 {
    public final q5a a;

    public t3a(q5a q5aVar) {
        this.a = q5aVar;
    }

    @Override
    public final void b() {
        this.a.k();
    }

    @Override
    public final void q(bf bfVar, int i) {
        q5a q5aVar = this.a;
        int i2 = q5aVar.c0;
        ConnectionsManager.getInstance(i2).sendRequest(new TLMethod<>(), null);
        cw6 e0 = cw6.e0(i2);
        ArrayList[] arrayListArr = e0.I0;
        ArrayList arrayList = arrayListArr[0];
        if (arrayList != null) {
            arrayList.clear();
        }
        e0.H0[0] = 0;
        e0.getMessagesStorage().a.b(new rv6(e0, (byte) 7));
        ArrayList arrayList2 = arrayListArr[0];
        q5aVar.A(false, true, true);
    }
}
