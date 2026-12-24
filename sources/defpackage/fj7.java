package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class fj7 implements cqc {
    public final byte a;
    public final pk7 b;

    public fj7(pk7 pk7Var, byte b) {
        this.a = b;
        this.b = pk7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        pk7 pk7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (pk7Var.b5 != messages_availableeffects) {
                    pk7Var.b5 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        qm.g(pk7Var.currentAccount).f(pk7Var.b5.documents);
                    }
                    pk7Var.getNotificationCenter().k(224, new Object[0]);
                }
                pk7Var.a5 = false;
                return;
            case 1:
                bm.g3(new uf7(pk7Var, (TLRPC.TL_help_appConfig) obj, (byte) 7));
                return;
            default:
                bm.g3(new dg7(pk7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 1));
                return;
        }
    }
}
