package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class li7 extends n81 {
    public final mj7 e;

    public li7(mj7 mj7Var) {
        super(3600000);
        this.e = mj7Var;
    }

    @Override
    public final void e(int i, Object obj, smc smcVar) {
        Void r3 = (Void) obj;
        am7.a0(i).a.b(new f33(i, smcVar, (byte) 29));
    }

    @Override
    public final void f(int i, Object obj, long j, m81 m81Var) {
        Void r2 = (Void) obj;
        TL_account.getWebBrowserSettings getwebbrowsersettings = new TL_account.getWebBrowserSettings();
        getwebbrowsersettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(getwebbrowsersettings, new tc((byte) 0), new hy4(m81Var, (byte) 21));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Void r3 = (Void) obj;
        am7.a0(i).a.b(new ki7(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 0));
    }

    @Override
    public final boolean j(Object obj) {
        Void r1 = (Void) obj;
        return false;
    }
}
