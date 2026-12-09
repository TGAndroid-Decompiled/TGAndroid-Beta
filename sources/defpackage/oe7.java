package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class oe7 implements Runnable {
    public final byte a;
    public final xi7 b;
    public final TL_account.TL_webBrowserSettings c;

    public oe7(xi7 xi7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = xi7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        xi7 xi7Var = this.b;
        switch (b) {
            case 0:
                je7 je7Var = xi7Var.r5;
                if (tL_webBrowserSettings != null) {
                    xi7Var.s5 = tL_webBrowserSettings;
                    xi7Var.getNotificationCenter().k(352, new Object[0]);
                }
                bm.r(je7Var);
                bm.g3(je7Var, 3600010L);
                return;
            default:
                if (tL_webBrowserSettings != null) {
                    xi7Var.s5 = tL_webBrowserSettings;
                    xi7Var.getNotificationCenter().k(352, new Object[0]);
                    return;
                }
                return;
        }
    }
}
