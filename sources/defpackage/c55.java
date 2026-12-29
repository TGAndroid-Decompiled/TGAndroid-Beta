package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class c55 implements Runnable {
    public final byte a;
    public final d55 b;
    public final dc7 c;
    public final TLRPC.TL_messageMediaGiveawayResults d;

    public c55(d55 d55Var, dc7 dc7Var, TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults, byte b) {
        this.a = b;
        this.b = d55Var;
        this.c = dc7Var;
        this.d = tL_messageMediaGiveawayResults;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = this.d;
        dc7 dc7Var = this.c;
        d55 d55Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new c55(d55Var, dc7Var, tL_messageMediaGiveawayResults, (byte) 1));
                return;
            default:
                pd2 pd2Var = d55Var.c;
                if (dc7.E0(dc7Var.k) == (-tL_messageMediaGiveawayResults.channel_id)) {
                    pd2Var.getDelegate().H(pd2Var, tL_messageMediaGiveawayResults.launch_msg_id, 0.0f, 0.0f, false);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", tL_messageMediaGiveawayResults.channel_id);
                bundle.putInt("message_id", tL_messageMediaGiveawayResults.launch_msg_id);
                LaunchActivity.R().presentFragment(new yv1(bundle));
                return;
        }
    }
}
