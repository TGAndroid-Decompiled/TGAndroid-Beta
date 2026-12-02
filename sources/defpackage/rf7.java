package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class rf7 implements qic {
    public final byte a;
    public final zg7 b;

    public rf7(zg7 zg7Var, byte b) {
        this.a = b;
        this.b = zg7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        zg7 zg7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (zg7Var.X4 != messages_availableeffects) {
                    zg7Var.X4 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        dm.g(zg7Var.currentAccount).f(zg7Var.X4.documents);
                    }
                    zg7Var.getNotificationCenter().k(219, new Object[0]);
                }
                zg7Var.W4 = false;
                return;
            case 1:
                ol.d3(new mr6(zg7Var, (TLRPC.TL_help_appConfig) obj, (byte) 29));
                return;
            default:
                ol.d3(new rc7(zg7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 0));
                return;
        }
    }
}
