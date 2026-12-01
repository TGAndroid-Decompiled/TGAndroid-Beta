package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class gf7 extends n71 {
    public final fg7 e;

    public gf7(fg7 fg7Var) {
        super(3600000);
        this.e = fg7Var;
    }

    @Override
    public final void e(int i, Object obj, ohc ohcVar) {
        Void r3 = (Void) obj;
        vi7.a0(i).a.c(new lm3(i, ohcVar, (byte) 27));
    }

    @Override
    public final void f(int i, Object obj, long j, m71 m71Var) {
        Void r2 = (Void) obj;
        TL_account.getWebBrowserSettings getwebbrowsersettings = new TL_account.getWebBrowserSettings();
        getwebbrowsersettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(getwebbrowsersettings, new hc((byte) 0), new ew4(m71Var, (byte) 21));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Void r3 = (Void) obj;
        vi7.a0(i).a.c(new lm3(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 28));
    }

    @Override
    public final boolean j(Object obj) {
        Void r1 = (Void) obj;
        return false;
    }
}
