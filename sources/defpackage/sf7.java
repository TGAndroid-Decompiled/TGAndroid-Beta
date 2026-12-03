package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class sf7 implements qic {
    public final byte a;
    public final ah7 b;

    public sf7(ah7 ah7Var, byte b) {
        this.a = b;
        this.b = ah7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ah7 ah7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (ah7Var.Z4 != messages_availableeffects) {
                    ah7Var.Z4 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        em.g(ah7Var.currentAccount).f(ah7Var.Z4.documents);
                    }
                    ah7Var.getNotificationCenter().k(219, new Object[0]);
                }
                ah7Var.Y4 = false;
                return;
            case 1:
                pl.e3(new nr6(ah7Var, (TLRPC.TL_help_appConfig) obj, (byte) 27));
                return;
            default:
                pl.e3(new rc7(ah7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 1));
                return;
        }
    }
}
