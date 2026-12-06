package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class c25 implements Runnable {
    public final byte a;
    public final d25 b;
    public final k97 c;
    public final TLRPC.TL_messageMediaGiveawayResults d;

    public c25(d25 d25Var, k97 k97Var, TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults, byte b) {
        this.a = b;
        this.b = d25Var;
        this.c = k97Var;
        this.d = tL_messageMediaGiveawayResults;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = this.d;
        k97 k97Var = this.c;
        d25 d25Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new c25(d25Var, k97Var, tL_messageMediaGiveawayResults, (byte) 1));
                return;
            default:
                qd2 qd2Var = d25Var.c;
                if (k97.B0(k97Var.k) == (-tL_messageMediaGiveawayResults.channel_id)) {
                    qd2Var.getDelegate().H(qd2Var, tL_messageMediaGiveawayResults.launch_msg_id, 0.0f, 0.0f, false);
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
