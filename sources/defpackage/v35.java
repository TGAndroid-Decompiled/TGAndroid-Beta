package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class v35 implements Runnable {
    public final byte a;
    public final w35 b;
    public final ab7 c;
    public final TLRPC.TL_messageMediaGiveawayResults d;

    public v35(w35 w35Var, ab7 ab7Var, TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults, byte b) {
        this.a = b;
        this.b = w35Var;
        this.c = ab7Var;
        this.d = tL_messageMediaGiveawayResults;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = this.d;
        ab7 ab7Var = this.c;
        w35 w35Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new v35(w35Var, ab7Var, tL_messageMediaGiveawayResults, (byte) 1));
                return;
            default:
                yd2 yd2Var = w35Var.c;
                if (ab7.B0(ab7Var.k) == (-tL_messageMediaGiveawayResults.channel_id)) {
                    yd2Var.getDelegate().N(yd2Var, tL_messageMediaGiveawayResults.launch_msg_id, 0.0f, 0.0f, false);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", tL_messageMediaGiveawayResults.channel_id);
                bundle.putInt("message_id", tL_messageMediaGiveawayResults.launch_msg_id);
                LaunchActivity.Q().presentFragment(new gw1(bundle));
                return;
        }
    }
}
