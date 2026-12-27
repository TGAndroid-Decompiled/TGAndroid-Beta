package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class ud6 implements Runnable {
    public final byte a;
    public final rx1 b;
    public final long c;
    public final TLRPC.Chat d;

    public ud6(rx1 rx1Var, long j, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = rx1Var;
        this.c = j;
        this.d = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.d;
        long j = this.c;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                x51.b0(rx1Var).I(2131624237, qo6.M0(2131744447, null), an.X2(qo6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                return;
            default:
                x51.b0(rx1Var).I(2131624237, qo6.M0(2131744447, null), an.X2(qo6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                return;
        }
    }
}
