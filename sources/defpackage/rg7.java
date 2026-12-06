package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class rg7 extends f81 {
    public final qh7 e;

    public rg7(qh7 qh7Var) {
        super(3600000);
        this.e = qh7Var;
    }

    @Override
    public final void e(int i, Object obj, fkc fkcVar) {
        Void r3 = (Void) obj;
        gk7.a0(i).a.b(new kn3(i, fkcVar, (byte) 28));
    }

    @Override
    public final void f(int i, Object obj, long j, e81 e81Var) {
        Void r2 = (Void) obj;
        TL_account.getWebBrowserSettings getwebbrowsersettings = new TL_account.getWebBrowserSettings();
        getwebbrowsersettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(getwebbrowsersettings, new sc((byte) 0), new ox4(e81Var, (byte) 21));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Void r3 = (Void) obj;
        gk7.a0(i).a.b(new kn3(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 29));
    }

    @Override
    public final boolean j(Object obj) {
        Void r1 = (Void) obj;
        return false;
    }
}
