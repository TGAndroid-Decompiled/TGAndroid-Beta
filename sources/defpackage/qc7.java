package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class qc7 implements Runnable {
    public final byte a;
    public final yg7 b;
    public final TL_account.TL_webBrowserSettings c;

    public qc7(yg7 yg7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = yg7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        yg7 yg7Var = this.b;
        switch (b) {
            case 0:
                nc7 nc7Var = yg7Var.n5;
                if (tL_webBrowserSettings != null) {
                    yg7Var.o5 = tL_webBrowserSettings;
                    yg7Var.getNotificationCenter().k(350, new Object[0]);
                }
                ol.r(nc7Var);
                ol.e3(nc7Var, 3600010L);
                return;
            default:
                if (tL_webBrowserSettings != null) {
                    yg7Var.o5 = tL_webBrowserSettings;
                    yg7Var.getNotificationCenter().k(350, new Object[0]);
                    return;
                }
                return;
        }
    }
}
