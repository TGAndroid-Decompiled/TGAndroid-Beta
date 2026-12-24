package defpackage;

import org.telegram.tgnet.tl.TL_account;
import org.telegram.tlgen.TLMethod_account_getWebBrowserSettings;
public final class pj7 extends k81 {
    public final pk7 e;

    public pj7(pk7 pk7Var) {
        super(3600000);
        this.e = pk7Var;
    }

    @Override
    public final void e(int i, Object obj, vpc vpcVar) {
        Void r3 = (Void) obj;
        en7.a0(i).a.b(new d33(i, vpcVar, (byte) 28));
    }

    @Override
    public final void f(int i, Object obj, long j, j81 j81Var) {
        Void r2 = (Void) obj;
        TLMethod_account_getWebBrowserSettings tLMethod_account_getWebBrowserSettings = new TLMethod_account_getWebBrowserSettings();
        tLMethod_account_getWebBrowserSettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(tLMethod_account_getWebBrowserSettings, new tc((byte) 0), new ny4(j81Var, (byte) 21));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Void r3 = (Void) obj;
        en7.a0(i).a.b(new d33(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 29));
    }

    @Override
    public final boolean j(Object obj) {
        Void r1 = (Void) obj;
        return false;
    }
}
