package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class ni7 extends n81 {
    public final oj7 e;

    public ni7(oj7 oj7Var) {
        super(3600000);
        this.e = oj7Var;
    }

    @Override
    public final void e(int i, Object obj, vmc vmcVar) {
        Void r3 = (Void) obj;
        cm7.a0(i).a.b(new f33(i, vmcVar, (byte) 29));
    }

    @Override
    public final void f(int i, Object obj, long j, m81 m81Var) {
        Void r2 = (Void) obj;
        TL_account.getWebBrowserSettings getwebbrowsersettings = new TL_account.getWebBrowserSettings();
        getwebbrowsersettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(getwebbrowsersettings, new tc((byte) 0), new jy4(m81Var, (byte) 21));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Void r3 = (Void) obj;
        cm7.a0(i).a.b(new mi7(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 0));
    }

    @Override
    public final boolean j(Object obj) {
        Void r1 = (Void) obj;
        return false;
    }
}
