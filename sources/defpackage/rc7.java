package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class rc7 implements Runnable {
    public final byte a;
    public final ah7 b;
    public final TL_account.TL_webBrowserSettings c;

    public rc7(ah7 ah7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = ah7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        ah7 ah7Var = this.b;
        switch (b) {
            case 0:
                if (tL_webBrowserSettings != null) {
                    ah7Var.q5 = tL_webBrowserSettings;
                    ah7Var.getNotificationCenter().k(350, new Object[0]);
                    return;
                }
                return;
            default:
                oc7 oc7Var = ah7Var.p5;
                if (tL_webBrowserSettings != null) {
                    ah7Var.q5 = tL_webBrowserSettings;
                    ah7Var.getNotificationCenter().k(350, new Object[0]);
                }
                pl.r(oc7Var);
                pl.f3(oc7Var, 3600010L);
                return;
        }
    }
}
