package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class ag7 extends z71 {
    public final zg7 e;

    public ag7(zg7 zg7Var) {
        super(3600000);
        this.e = zg7Var;
    }

    @Override
    public final void e(int i, Object obj, jic jicVar) {
        Void r3 = (Void) obj;
        pj7.a0(i).a.c(new en3(i, jicVar, (byte) 28));
    }

    @Override
    public final void f(int i, Object obj, long j, y71 y71Var) {
        Void r2 = (Void) obj;
        TL_account.getWebBrowserSettings getwebbrowsersettings = new TL_account.getWebBrowserSettings();
        getwebbrowsersettings.hash = j;
        this.e.getConnectionsManager().sendRequestTyped(getwebbrowsersettings, new pc((byte) 0), new zw4(y71Var, (byte) 21));
    }

    @Override
    public final void g(int i, Object obj, Object obj2) {
        Void r3 = (Void) obj;
        pj7.a0(i).a.c(new en3(i, (TL_account.TL_webBrowserSettings) obj2, (byte) 29));
    }

    @Override
    public final boolean j(Object obj) {
        Void r1 = (Void) obj;
        return false;
    }
}
