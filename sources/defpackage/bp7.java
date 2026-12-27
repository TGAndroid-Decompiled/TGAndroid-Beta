package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class bp7 implements qhe {
    public final byte a;
    public final kq7 b;

    public bp7(kq7 kq7Var, byte b) {
        this.a = b;
        this.b = kq7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (kq7Var.f5 != messages_availableeffects) {
                    kq7Var.f5 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        pn.g(kq7Var.currentAccount).f(kq7Var.f5.documents);
                    }
                    kq7Var.getNotificationCenter().k(224, new Object[0]);
                }
                kq7Var.e5 = false;
                return;
            case 1:
                an.h3(new xd7(kq7Var, (TLRPC.TL_help_appConfig) obj, (byte) 16));
                return;
            default:
                an.h3(new wl7(kq7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 0));
                return;
        }
    }
}
