package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class v97 implements Runnable {
    public final byte a;
    public final ce7 b;
    public final TL_account.TL_webBrowserSettings c;

    public v97(ce7 ce7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = ce7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        ce7 ce7Var = this.b;
        switch (b) {
            case 0:
                s97 s97Var = ce7Var.n5;
                if (tL_webBrowserSettings != null) {
                    ce7Var.o5 = tL_webBrowserSettings;
                    ce7Var.getNotificationCenter().k(350, new Object[0]);
                }
                gl.r(s97Var);
                gl.e3(s97Var, 3600010L);
                return;
            default:
                if (tL_webBrowserSettings != null) {
                    ce7Var.o5 = tL_webBrowserSettings;
                    ce7Var.getNotificationCenter().k(350, new Object[0]);
                    return;
                }
                return;
        }
    }
}
