package defpackage;

import android.view.View;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class lgb {
    public int a;
    public View b;

    public lgb() {
        ConnectionsManager.generateClassGuid();
    }

    public final void a(long j, View view, jgb jgbVar) {
        int i = t9f.w0;
        this.a = i;
        this.b = view;
        mk7 w1 = mk7.w1(i);
        w1.S1().g0(j, true);
        view.invalidate();
        ?? tLMethod = new TLMethod();
        tLMethod.peer = mk7.w1(this.a).n1(j);
        ConnectionsManager.getInstance(this.a).sendRequest(tLMethod, new ut2(this, j, view, jgbVar, w1, (byte) 3));
    }
}
