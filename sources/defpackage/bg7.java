package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class bg7 implements fkc {
    public final byte a;
    public final kh7 b;

    public bg7(kh7 kh7Var, byte b) {
        this.a = b;
        this.b = kh7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        kh7 kh7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (kh7Var.Z4 != messages_availableeffects) {
                    kh7Var.Z4 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        em.g(kh7Var.currentAccount).f(kh7Var.Z4.documents);
                    }
                    kh7Var.getNotificationCenter().k(221, new Object[0]);
                }
                kh7Var.Y4 = false;
                return;
            case 1:
                pl.e3(new fd7(kh7Var, (TLRPC.TL_help_appConfig) obj, (byte) 0));
                return;
            default:
                pl.e3(new zc7(kh7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 1));
                return;
        }
    }
}
