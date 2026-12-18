package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class rc6 implements Runnable {
    public final byte a;
    public final zw1 b;
    public final long c;
    public final TLRPC.Chat d;

    public rc6(zw1 zw1Var, long j, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = zw1Var;
        this.c = j;
        this.d = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.d;
        long j = this.c;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.G1;
                d51.b0(zw1Var).I(2131624236, on6.M0(2131744518, null), cm.V2(on6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                return;
            default:
                d51.b0(zw1Var).I(2131624236, on6.M0(2131744518, null), cm.V2(on6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                return;
        }
    }
}
