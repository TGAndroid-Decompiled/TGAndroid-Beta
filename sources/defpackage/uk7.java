package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class uk7 implements Runnable {
    public final byte a;
    public final ep7 b;
    public final TL_account.TL_webBrowserSettings c;

    public uk7(ep7 ep7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                qk7 qk7Var = ep7Var.u5;
                if (tL_webBrowserSettings != null) {
                    ep7Var.v5 = tL_webBrowserSettings;
                    ep7Var.getNotificationCenter().k(352, new Object[0]);
                }
                cm.r(qk7Var);
                cm.g3(qk7Var, 3600010L);
                return;
            default:
                if (tL_webBrowserSettings != null) {
                    ep7Var.v5 = tL_webBrowserSettings;
                    ep7Var.getNotificationCenter().k(352, new Object[0]);
                    return;
                }
                return;
        }
    }
}
