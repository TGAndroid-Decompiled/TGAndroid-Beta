package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class di7 implements cnc {
    public final byte a;
    public final oj7 b;

    public di7(oj7 oj7Var, byte b) {
        this.a = b;
        this.b = oj7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        oj7 oj7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (oj7Var.b5 != messages_availableeffects) {
                    oj7Var.b5 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        qm.g(oj7Var.currentAccount).f(oj7Var.b5.documents);
                    }
                    oj7Var.getNotificationCenter().k(221, new Object[0]);
                }
                oj7Var.a5 = false;
                return;
            case 1:
                bm.f3(new df7(oj7Var, (TLRPC.TL_help_appConfig) obj, (byte) 4));
                return;
            default:
                bm.f3(new ff7(oj7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 0));
                return;
        }
    }
}
