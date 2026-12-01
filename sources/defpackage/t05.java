package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class t05 implements Runnable {
    public final byte a;
    public final u05 b;
    public final a87 c;
    public final TLRPC.TL_messageMediaGiveawayResults d;

    public t05(u05 u05Var, a87 a87Var, TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults, byte b) {
        this.a = b;
        this.b = u05Var;
        this.c = a87Var;
        this.d = tL_messageMediaGiveawayResults;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = this.d;
        a87 a87Var = this.c;
        u05 u05Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new t05(u05Var, a87Var, tL_messageMediaGiveawayResults, (byte) 1));
                return;
            default:
                yc2 yc2Var = u05Var.c;
                if (a87.B0(a87Var.k) == (-tL_messageMediaGiveawayResults.channel_id)) {
                    yc2Var.getDelegate().H(yc2Var, tL_messageMediaGiveawayResults.launch_msg_id, 0.0f, 0.0f, false);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", tL_messageMediaGiveawayResults.channel_id);
                bundle.putInt("message_id", tL_messageMediaGiveawayResults.launch_msg_id);
                LaunchActivity.Q().presentFragment(new ov1(bundle));
                return;
        }
    }
}
