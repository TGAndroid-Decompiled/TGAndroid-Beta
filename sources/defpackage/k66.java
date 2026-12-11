package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class k66 implements Runnable {
    public final byte a;
    public final hw1 b;
    public final long c;
    public final TLRPC.Chat d;

    public k66(hw1 hw1Var, long j, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = hw1Var;
        this.c = j;
        this.d = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.d;
        long j = this.c;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.D1;
                m41.b0(hw1Var).I(2131624223, jh6.M0(2131744570, null), am.V2(jh6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                return;
            default:
                m41.b0(hw1Var).I(2131624223, jh6.M0(2131744570, null), am.V2(jh6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                return;
        }
    }
}
