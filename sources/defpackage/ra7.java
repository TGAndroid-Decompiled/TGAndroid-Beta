package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class ra7 implements Runnable {
    public final byte a;
    public final ye7 b;
    public final TL_account.TL_webBrowserSettings c;

    public ra7(ye7 ye7Var, TL_account.TL_webBrowserSettings tL_webBrowserSettings, byte b) {
        this.a = b;
        this.b = ye7Var;
        this.c = tL_webBrowserSettings;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TL_account.TL_webBrowserSettings tL_webBrowserSettings = this.c;
        ye7 ye7Var = this.b;
        switch (b) {
            case 0:
                oa7 oa7Var = ye7Var.o5;
                if (tL_webBrowserSettings != null) {
                    ye7Var.p5 = tL_webBrowserSettings;
                    ye7Var.getNotificationCenter().k(350, new Object[0]);
                }
                hm.r(oa7Var);
                hm.d3(oa7Var, 3600010L);
                return;
            default:
                if (tL_webBrowserSettings != null) {
                    ye7Var.p5 = tL_webBrowserSettings;
                    ye7Var.getNotificationCenter().k(350, new Object[0]);
                    return;
                }
                return;
        }
    }
}
