package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class qd7 implements rfc {
    public final byte a;
    public final ye7 b;

    public qd7(ye7 ye7Var, byte b) {
        this.a = b;
        this.b = ye7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ye7 ye7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (ye7Var.Y4 != messages_availableeffects) {
                    ye7Var.Y4 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        wm.g(ye7Var.currentAccount).f(ye7Var.Y4.documents);
                    }
                    ye7Var.getNotificationCenter().k(219, new Object[0]);
                }
                ye7Var.X4 = false;
                return;
            case 1:
                hm.c3(new sa7(ye7Var, (TLRPC.TL_help_appConfig) obj, (byte) 0));
                return;
            default:
                hm.c3(new ra7(ye7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 0));
                return;
        }
    }
}
