package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class bm7 implements Runnable {
    public final byte a;
    public final cq7 b;
    public final TL_account.TL_webBrowserSettings c;

    public bm7(cq7 cq7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = cq7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        cq7 cq7Var = this.b;
        switch (b) {
            case 0:
                if (tL_webBrowserSettings != null) {
                    cq7Var.w5 = tL_webBrowserSettings;
                    cq7Var.getNotificationCenter().k(356, new Object[0]);
                    return;
                }
                return;
            default:
                ml7 ml7Var = cq7Var.v5;
                if (tL_webBrowserSettings != null) {
                    cq7Var.w5 = tL_webBrowserSettings;
                    cq7Var.getNotificationCenter().k(356, new Object[0]);
                }
                cn.r(ml7Var);
                cn.h3(ml7Var, 3600010L);
                return;
        }
    }
}
