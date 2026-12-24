package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class dg7 implements Runnable {
    public final byte a;
    public final pk7 b;
    public final TL_account.TL_webBrowserSettings c;

    public dg7(pk7 pk7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = pk7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        pk7 pk7Var = this.b;
        switch (b) {
            case 0:
                if (tL_webBrowserSettings != null) {
                    pk7Var.s5 = tL_webBrowserSettings;
                    pk7Var.getNotificationCenter().k(355, new Object[0]);
                    return;
                }
                return;
            default:
                cg7 cg7Var = pk7Var.r5;
                if (tL_webBrowserSettings != null) {
                    pk7Var.s5 = tL_webBrowserSettings;
                    pk7Var.getNotificationCenter().k(355, new Object[0]);
                }
                bm.r(cg7Var);
                bm.h3(cg7Var, 3600010L);
                return;
        }
    }
}
