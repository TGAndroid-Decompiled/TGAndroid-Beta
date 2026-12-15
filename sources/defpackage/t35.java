package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class t35 implements Runnable {
    public final byte a;
    public final u35 b;
    public final xa7 c;
    public final TLRPC.TL_messageMediaGiveawayResults d;

    public t35(u35 u35Var, xa7 xa7Var, TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults, byte b) {
        this.a = b;
        this.b = u35Var;
        this.c = xa7Var;
        this.d = tL_messageMediaGiveawayResults;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messageMediaGiveawayResults tL_messageMediaGiveawayResults = this.d;
        xa7 xa7Var = this.c;
        u35 u35Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new t35(u35Var, xa7Var, tL_messageMediaGiveawayResults, (byte) 1));
                return;
            default:
                yd2 yd2Var = u35Var.c;
                if (xa7.B0(xa7Var.k) == (-tL_messageMediaGiveawayResults.channel_id)) {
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
