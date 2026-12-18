package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class un7 implements yvc {
    public final byte a;
    public final ep7 b;

    public un7(ep7 ep7Var, byte b) {
        this.a = b;
        this.b = ep7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (ep7Var.e5 != messages_availableeffects) {
                    ep7Var.e5 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        rm.g(ep7Var.currentAccount).f(ep7Var.e5.documents);
                    }
                    ep7Var.getNotificationCenter().k(221, new Object[0]);
                }
                ep7Var.d5 = false;
                return;
            case 1:
                cm.f3(new kg7(ep7Var, (TLRPC.TL_help_appConfig) obj, (byte) 13));
                return;
            default:
                cm.f3(new uk7(ep7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 0));
                return;
        }
    }
}
