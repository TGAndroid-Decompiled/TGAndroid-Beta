package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class u46 implements Runnable {
    public final byte a;
    public final bw1 b;
    public final long c;
    public final TLRPC.Chat d;

    public u46(bw1 bw1Var, long j, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = j;
        this.d = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.d;
        long j = this.c;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                b41.b0(bw1Var).I(2131624222, of6.M0(2131744637, null), ol.T2(of6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                return;
            default:
                b41.b0(bw1Var).I(2131624222, of6.M0(2131744637, null), ol.T2(of6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                return;
        }
    }
}
