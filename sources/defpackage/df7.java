package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class df7 implements Runnable {
    public final byte a;
    public final mj7 b;
    public final TL_account.TL_webBrowserSettings c;

    public df7(mj7 mj7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = mj7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        mj7 mj7Var = this.b;
        switch (b) {
            case 0:
                ye7 ye7Var = mj7Var.r5;
                if (tL_webBrowserSettings != null) {
                    mj7Var.s5 = tL_webBrowserSettings;
                    mj7Var.getNotificationCenter().k(352, new Object[0]);
                }
                bm.r(ye7Var);
                bm.g3(ye7Var, 3600010L);
                return;
            default:
                if (tL_webBrowserSettings != null) {
                    mj7Var.s5 = tL_webBrowserSettings;
                    mj7Var.getNotificationCenter().k(352, new Object[0]);
                    return;
                }
                return;
        }
    }
}
