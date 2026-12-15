package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class ff7 implements Runnable {
    public final byte a;
    public final oj7 b;
    public final TL_account.TL_webBrowserSettings c;

    public ff7(oj7 oj7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = oj7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        oj7 oj7Var = this.b;
        switch (b) {
            case 0:
                af7 af7Var = oj7Var.r5;
                if (tL_webBrowserSettings != null) {
                    oj7Var.s5 = tL_webBrowserSettings;
                    oj7Var.getNotificationCenter().k(352, new Object[0]);
                }
                bm.r(af7Var);
                bm.g3(af7Var, 3600010L);
                return;
            default:
                if (tL_webBrowserSettings != null) {
                    oj7Var.s5 = tL_webBrowserSettings;
                    oj7Var.getNotificationCenter().k(352, new Object[0]);
                    return;
                }
                return;
        }
    }
}
