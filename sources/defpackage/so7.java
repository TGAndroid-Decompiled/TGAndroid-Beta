package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class so7 implements cxc {
    public final byte a;
    public final cq7 b;

    public so7(cq7 cq7Var, byte b) {
        this.a = b;
        this.b = cq7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        cq7 cq7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (cq7Var.f5 != messages_availableeffects) {
                    cq7Var.f5 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        rn.g(cq7Var.currentAccount).f(cq7Var.f5.documents);
                    }
                    cq7Var.getNotificationCenter().k(224, new Object[0]);
                }
                cq7Var.e5 = false;
                return;
            case 1:
                cn.g3(new td7(cq7Var, (TLRPC.TL_help_appConfig) obj, (byte) 15));
                return;
            default:
                cn.g3(new bm7(cq7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 1));
                return;
        }
    }
}
