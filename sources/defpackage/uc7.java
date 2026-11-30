package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class uc7 implements gfc {
    public final byte a;
    public final ce7 b;

    public uc7(ce7 ce7Var, byte b) {
        this.a = b;
        this.b = ce7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ce7 ce7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (ce7Var.X4 != messages_availableeffects) {
                    ce7Var.X4 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        vl.g(ce7Var.currentAccount).f(ce7Var.X4.documents);
                    }
                    ce7Var.getNotificationCenter().k(220, new Object[0]);
                }
                ce7Var.W4 = false;
                return;
            case 1:
                gl.d3(new ro6(ce7Var, (TLRPC.TL_help_appConfig) obj, (byte) 29));
                return;
            default:
                gl.d3(new v97(ce7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 0));
                return;
        }
    }
}
