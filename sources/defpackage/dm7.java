package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class dm7 implements Runnable {
    public final byte a;
    public final pq7 b;
    public final TL_account.TL_webBrowserSettings c;

    public dm7(pq7 pq7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = pq7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                if (tL_webBrowserSettings != null) {
                    pq7Var.w5 = tL_webBrowserSettings;
                    pq7Var.getNotificationCenter().k(356, new Object[0]);
                    return;
                }
                return;
            default:
                cm7 cm7Var = pq7Var.v5;
                if (tL_webBrowserSettings != null) {
                    pq7Var.w5 = tL_webBrowserSettings;
                    pq7Var.getNotificationCenter().k(356, new Object[0]);
                }
                cn.r(cm7Var);
                cn.h3(cm7Var, 3600010L);
                return;
        }
    }
}
