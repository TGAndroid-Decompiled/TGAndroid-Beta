package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class u76 implements Runnable {
    public final byte a;
    public final zv1 b;
    public final long c;
    public final TLRPC.Chat d;

    public u76(zv1 zv1Var, long j, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = j;
        this.d = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.d;
        long j = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.G1;
                j41.b0(zv1Var).I(2131624224, wi6.M0(2131744475, null), bm.W2(wi6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                return;
            default:
                j41.b0(zv1Var).I(2131624224, wi6.M0(2131744475, null), bm.W2(wi6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                return;
        }
    }
}
