package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class eo7 extends e91 {
    public final ep7 e;

    public eo7(ep7 ep7Var) {
        super(3600000);
        this.e = ep7Var;
    }

    @Override
    public final void e(int i, Object obj, rvc rvcVar) {
        Void r3 = (Void) obj;
        sr7.a0(i).a.b(new k43(i, rvcVar, (byte) 29));
    }

    @Override
    public final void f(int i, Object obj, long j, d91 d91Var) {
        Void r2 = (Void) obj;
        TL_account.getWebBrowserSettings getwebbrowsersettings = new TL_account.getWebBrowserSettings();
        getwebbrowsersettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(getwebbrowsersettings, new tc((byte) 0), new k25(d91Var, (byte) 21));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Void r3 = (Void) obj;
        sr7.a0(i).a.b(new do7(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 0));
    }

    @Override
    public final boolean j(Object obj) {
        Void r1 = (Void) obj;
        return false;
    }
}
