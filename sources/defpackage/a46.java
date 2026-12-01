package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class a46 implements Runnable {
    public final byte a;
    public final ov1 b;
    public final long c;
    public final TLRPC.Chat d;

    public a46(ov1 ov1Var, long j, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = j;
        this.d = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.d;
        long j = this.c;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                p31.b0(ov1Var).I(2131624222, ue6.M0(2131744643, null), gl.T2(ue6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                return;
            default:
                p31.b0(ov1Var).I(2131624222, ue6.M0(2131744643, null), gl.T2(ue6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                return;
        }
    }
}
