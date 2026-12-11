package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class ce7 implements Runnable {
    public final byte a;
    public final li7 b;
    public final TL_account.TL_webBrowserSettings c;

    public ce7(li7 li7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = li7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        li7 li7Var = this.b;
        switch (b) {
            case 0:
                xd7 xd7Var = li7Var.r5;
                if (tL_webBrowserSettings != null) {
                    li7Var.s5 = tL_webBrowserSettings;
                    li7Var.getNotificationCenter().k(352, new Object[0]);
                }
                am.r(xd7Var);
                am.g3(xd7Var, 3600010L);
                return;
            default:
                if (tL_webBrowserSettings != null) {
                    li7Var.s5 = tL_webBrowserSettings;
                    li7Var.getNotificationCenter().k(352, new Object[0]);
                    return;
                }
                return;
        }
    }
}
