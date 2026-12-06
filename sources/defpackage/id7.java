package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class id7 implements Runnable {
    public final byte a;
    public final qh7 b;
    public final TL_account.TL_webBrowserSettings c;

    public id7(qh7 qh7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = qh7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        qh7 qh7Var = this.b;
        switch (b) {
            case 0:
                ed7 ed7Var = qh7Var.r5;
                if (tL_webBrowserSettings != null) {
                    qh7Var.s5 = tL_webBrowserSettings;
                    qh7Var.getNotificationCenter().k(352, new Object[0]);
                }
                ul.r(ed7Var);
                ul.f3(ed7Var, 3600010L);
                return;
            default:
                if (tL_webBrowserSettings != null) {
                    qh7Var.s5 = tL_webBrowserSettings;
                    qh7Var.getNotificationCenter().k(352, new Object[0]);
                    return;
                }
                return;
        }
    }
}
