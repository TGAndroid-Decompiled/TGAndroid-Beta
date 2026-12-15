package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class j76 implements Runnable {
    public final byte a;
    public final gw1 b;
    public final long c;
    public final TLRPC.Chat d;

    public j76(gw1 gw1Var, long j, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = j;
        this.d = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.d;
        long j = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.D1;
                m41.b0(gw1Var).I(2131624223, ii6.M0(2131744554, null), bm.V2(ii6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                return;
            default:
                m41.b0(gw1Var).I(2131624223, ii6.M0(2131744554, null), bm.V2(ii6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                return;
        }
    }
}
