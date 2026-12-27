package defpackage;

import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_account;
public final class kp7 extends z91 {
    public final kq7 e;

    public kp7(kq7 kq7Var) {
        super(3600000);
        this.e = kq7Var;
    }

    @Override
    public final void e(int i, Object obj, jhe jheVar) {
        Void r3 = (Void) obj;
        at7.b0(i).a.b(new f53(i, jheVar, (byte) 28));
    }

    @Override
    public final void f(int i, Object obj, long j, y91 y91Var) {
        Void r2 = (Void) obj;
        ?? tLMethod = new TLMethod();
        tLMethod.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(tLMethod, new oc((byte) 0), new j35(y91Var, (byte) 21));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Void r3 = (Void) obj;
        at7.b0(i).a.b(new f53(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 29));
    }

    @Override
    public final boolean j(Object obj) {
        Void r1 = (Void) obj;
        return false;
    }
}
