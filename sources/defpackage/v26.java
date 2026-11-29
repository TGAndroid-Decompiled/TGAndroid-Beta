package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class v26 implements Runnable {
    public final byte a;
    public final zv1 b;
    public final long c;
    public final TLRPC.Chat d;

    public v26(zv1 zv1Var, long j, TLRPC.Chat chat, byte b) {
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
                String str = LaunchActivity.C1;
                d41.b0(zv1Var).I(2131624220, nd6.M0(2131744619, null), hm.S2(nd6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                return;
            default:
                d41.b0(zv1Var).I(2131624220, nd6.M0(2131744619, null), hm.S2(nd6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                return;
        }
    }
}
