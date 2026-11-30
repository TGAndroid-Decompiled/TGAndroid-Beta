package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class fe7 extends c71 {
    public final ef7 e;

    public fe7(ef7 ef7Var) {
        super(3600000);
        this.e = ef7Var;
    }

    @Override
    public final void e(int i, Object obj, ggc ggcVar) {
        Void r3 = (Void) obj;
        uh7.a0(i).a.c(new tl3(i, ggcVar, (byte) 27));
    }

    @Override
    public final void f(int i, Object obj, long j, b71 b71Var) {
        Void r2 = (Void) obj;
        TL_account.getWebBrowserSettings getwebbrowsersettings = new TL_account.getWebBrowserSettings();
        getwebbrowsersettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(getwebbrowsersettings, new ic((byte) 0), new iv4(b71Var, (byte) 21));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Void r3 = (Void) obj;
        uh7.a0(i).a.c(new tl3(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 28));
    }

    @Override
    public final boolean j(Object obj) {
        Void r1 = (Void) obj;
        return false;
    }
}
