package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class lg7 extends a81 {
    public final kh7 e;

    public lg7(kh7 kh7Var) {
        super(3600000);
        this.e = kh7Var;
    }

    @Override
    public final void e(int i, Object obj, yjc yjcVar) {
        Void r3 = (Void) obj;
        ak7.a0(i).a.b(new en3(i, yjcVar, (byte) 28));
    }

    @Override
    public final void f(int i, Object obj, long j, z71 z71Var) {
        Void r2 = (Void) obj;
        TL_account.getWebBrowserSettings getwebbrowsersettings = new TL_account.getWebBrowserSettings();
        getwebbrowsersettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(getwebbrowsersettings, new qc((byte) 0), new ix4(z71Var, (byte) 21));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Void r3 = (Void) obj;
        ak7.a0(i).a.b(new en3(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 29));
    }

    @Override
    public final boolean j(Object obj) {
        Void r1 = (Void) obj;
        return false;
    }
}
