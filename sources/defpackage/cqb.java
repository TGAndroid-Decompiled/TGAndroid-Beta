package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class cqb {
    public int a;
    public View b;

    public cqb() {
        ConnectionsManager.generateClassGuid();
    }

    public final void a(long j, View view, aqb aqbVar) {
        int i = mfe.w0;
        this.a = i;
        this.b = view;
        kq7 w1 = kq7.w1(i);
        w1.S1().g0(j, true);
        view.invalidate();
        ?? tLMethod = new TLMethod();
        tLMethod.peer = kq7.w1(this.a).n1(j);
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new iw2(this, j, view, aqbVar, w1, (byte) 3));
    }
}
