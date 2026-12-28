package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class seb {
    public int a;
    public View b;

    public seb() {
        ConnectionsManager.generateClassGuid();
    }

    public final void a(long j, View view, qeb qebVar) {
        int i = b6f.w0;
        this.a = i;
        this.b = view;
        gj7 w1 = gj7.w1(i);
        w1.S1().g0(j, true);
        view.invalidate();
        ?? tLMethod = new TLMethod();
        tLMethod.peer = gj7.w1(this.a).n1(j);
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new tt2(this, j, view, qebVar, w1, (byte) 3));
    }
}
