package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class qf7 implements pic {
    public final byte a;
    public final yg7 b;

    public qf7(yg7 yg7Var, byte b) {
        this.a = b;
        this.b = yg7Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        yg7 yg7Var = this.b;
        switch (b) {
            case 0:
                TLRPC.messages_AvailableEffects messages_availableeffects = (TLRPC.messages_AvailableEffects) obj;
                if (yg7Var.X4 != messages_availableeffects) {
                    yg7Var.X4 = messages_availableeffects;
                    if (messages_availableeffects != null) {
                        dm.g(yg7Var.currentAccount).f(yg7Var.X4.documents);
                    }
                    yg7Var.getNotificationCenter().k(219, new Object[0]);
                }
                yg7Var.W4 = false;
                return;
            case 1:
                ol.d3(new lr6(yg7Var, (TLRPC.TL_help_appConfig) obj, (byte) 29));
                return;
            default:
                ol.d3(new qc7(yg7Var, (TL_account.TL_webBrowserSettings) obj, (byte) 0));
                return;
        }
    }
}
