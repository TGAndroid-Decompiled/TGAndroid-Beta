package defpackage;

import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getWebBrowserSettings;
public final class pp7 extends fa1 {
    public final pq7 e;

    public pp7(pq7 pq7Var) {
        super(3600000);
        this.e = pq7Var;
    }

    @Override
    public final void e(int i, Object obj, dyc dycVar) {
        Void r3 = (Void) obj;
        et7.a0(i).a.b(new n53(i, dycVar, (byte) 28));
    }

    @Override
    public final void f(int i, Object obj, long j, ea1 ea1Var) {
        Void r2 = (Void) obj;
        TLMethod_account_getWebBrowserSettings tLMethod_account_getWebBrowserSettings = new TLMethod_account_getWebBrowserSettings();
        tLMethod_account_getWebBrowserSettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(tLMethod_account_getWebBrowserSettings, new oc((byte) 0), new o35(ea1Var, (byte) 21));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Void r3 = (Void) obj;
        et7.a0(i).a.b(new n53(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 29));
    }

    @Override
    public final boolean j(Object obj) {
        Void r1 = (Void) obj;
        return false;
    }
}
