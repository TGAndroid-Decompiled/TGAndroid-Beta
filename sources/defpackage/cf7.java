package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class cf7 implements Runnable {
    public final byte a;
    public final lj7 b;
    public final TL_account.TL_webBrowserSettings c;

    public cf7(lj7 lj7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = lj7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        lj7 lj7Var = this.b;
        switch (b) {
            case 0:
                xe7 xe7Var = lj7Var.r5;
                if (tL_webBrowserSettings != null) {
                    lj7Var.s5 = tL_webBrowserSettings;
                    lj7Var.getNotificationCenter().k(352, new Object[0]);
                }
                bm.r(xe7Var);
                bm.g3(xe7Var, 3600010L);
                return;
            default:
                if (tL_webBrowserSettings != null) {
                    lj7Var.s5 = tL_webBrowserSettings;
                    lj7Var.getNotificationCenter().k(352, new Object[0]);
                    return;
                }
                return;
        }
    }
}
