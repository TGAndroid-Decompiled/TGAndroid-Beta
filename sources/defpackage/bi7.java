package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class bi7 implements zmc {
    public final byte a;
    public final mj7 b;

    public bi7(mj7 mj7Var, byte b) {
        this.a = b;
        this.b = mj7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        mj7 mj7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (mj7Var.b5 != messages_availableeffects) {
                    mj7Var.b5 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        qm.g(mj7Var.currentAccount).f(mj7Var.b5.documents);
                    }
                    mj7Var.getNotificationCenter().k(221, new Object[0]);
                }
                mj7Var.a5 = false;
                return;
            case 1:
                bm.f3(new bf7(mj7Var, (TLRPC.TL_help_appConfig) obj, (byte) 4));
                return;
            default:
                bm.f3(new df7(mj7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 0));
                return;
        }
    }
}
