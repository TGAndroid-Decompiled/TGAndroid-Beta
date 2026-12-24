package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class fp7 implements kyc {
    public final byte a;
    public final pq7 b;

    public fp7(pq7 pq7Var, byte b) {
        this.a = b;
        this.b = pq7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        pq7 pq7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (pq7Var.f5 != messages_availableeffects) {
                    pq7Var.f5 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        rn.g(pq7Var.currentAccount).f(pq7Var.f5.documents);
                    }
                    pq7Var.getNotificationCenter().k(224, new Object[0]);
                }
                pq7Var.e5 = false;
                return;
            case 1:
                cn.g3(new fe7(pq7Var, (TLRPC.TL_help_appConfig) obj, (byte) 16));
                return;
            default:
                cn.g3(new dm7(pq7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 1));
                return;
        }
    }
}
