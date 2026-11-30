package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class dd7 extends c71 {
    public final ce7 e;

    public dd7(ce7 ce7Var) {
        super(3600000);
        this.e = ce7Var;
    }

    @Override
    public final void e(int i, Object obj, zec zecVar) {
        Void r3 = (Void) obj;
        rg7.a0(i).a.c(new rl3(i, zecVar, (byte) 27));
    }

    @Override
    public final void f(int i, Object obj, long j, b71 b71Var) {
        Void r2 = (Void) obj;
        TL_account.getWebBrowserSettings getwebbrowsersettings = new TL_account.getWebBrowserSettings();
        getwebbrowsersettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(getwebbrowsersettings, new hc((byte) 0), new vu4(b71Var, (byte) 20));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Void r3 = (Void) obj;
        rg7.a0(i).a.c(new rl3(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 28));
    }

    @Override
    public final boolean j(Object obj) {
        Void r1 = (Void) obj;
        return false;
    }
}
