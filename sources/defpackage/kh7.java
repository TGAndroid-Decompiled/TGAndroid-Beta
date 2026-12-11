package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class kh7 extends k81 {
    public final li7 e;

    public kh7(li7 li7Var) {
        super(3600000);
        this.e = li7Var;
    }

    @Override
    public final void e(int i, Object obj, qkc qkcVar) {
        Void r3 = (Void) obj;
        zk7.a0(i).a.b(new t23(i, qkcVar, (byte) 29));
    }

    @Override
    public final void f(int i, Object obj, long j, j81 j81Var) {
        Void r2 = (Void) obj;
        TL_account.getWebBrowserSettings getwebbrowsersettings = new TL_account.getWebBrowserSettings();
        getwebbrowsersettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(getwebbrowsersettings, new sc((byte) 0), new qx4(j81Var, (byte) 21));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Void r3 = (Void) obj;
        zk7.a0(i).a.b(new jh7(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 0));
    }

    @Override
    public final boolean j(Object obj) {
        Void r1 = (Void) obj;
        return false;
    }
}
