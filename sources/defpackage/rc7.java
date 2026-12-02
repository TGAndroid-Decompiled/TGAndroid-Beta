package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class rc7 implements Runnable {
    public final byte a;
    public final zg7 b;
    public final TL_account.TL_webBrowserSettings c;

    public rc7(zg7 zg7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = zg7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        zg7 zg7Var = this.b;
        switch (b) {
            case 0:
                oc7 oc7Var = zg7Var.n5;
                if (tL_webBrowserSettings != null) {
                    zg7Var.o5 = tL_webBrowserSettings;
                    zg7Var.getNotificationCenter().k(350, new Object[0]);
                }
                ol.r(oc7Var);
                ol.e3(oc7Var, 3600010L);
                return;
            default:
                if (tL_webBrowserSettings != null) {
                    zg7Var.o5 = tL_webBrowserSettings;
                    zg7Var.getNotificationCenter().k(350, new Object[0]);
                    return;
                }
                return;
        }
    }
}
