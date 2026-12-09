package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class h35 implements Runnable {
    public final byte a;
    public final i35 b;
    public final pa7 c;
    public final TLRPC.TL_messageMediaGiveawayResults d;

    public h35(i35 i35Var, pa7 pa7Var, TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults, byte b) {
        this.a = b;
        this.b = i35Var;
        this.c = pa7Var;
        this.d = tL_messageMediaGiveawayResults;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = this.d;
        pa7 pa7Var = this.c;
        i35 i35Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new h35(i35Var, pa7Var, tL_messageMediaGiveawayResults, (byte) 1));
                return;
            default:
                vd2 vd2Var = i35Var.c;
                if (pa7.B0(pa7Var.k) == (-tL_messageMediaGiveawayResults.channel_id)) {
                    vd2Var.getDelegate().G(vd2Var, tL_messageMediaGiveawayResults.launch_msg_id, 0.0f, 0.0f, false);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", tL_messageMediaGiveawayResults.channel_id);
                bundle.putInt("message_id", tL_messageMediaGiveawayResults.launch_msg_id);
                LaunchActivity.Q().presentFragment(new kw1(bundle));
                return;
        }
    }
}
