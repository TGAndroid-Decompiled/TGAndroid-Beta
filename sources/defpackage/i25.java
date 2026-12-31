package defpackage;

import android.os.Bundle;
import org.telegram.ui.LaunchActivity;
public final class i25 implements Runnable {
    public final byte a;
    public final j25 b;
    public final z77 c;
    public final bgc d;

    public i25(j25 j25Var, z77 z77Var, bgc bgcVar, byte b) {
        this.a = b;
        this.b = j25Var;
        this.c = z77Var;
        this.d = bgcVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bgc bgcVar = this.d;
        z77 z77Var = this.c;
        j25 j25Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new i25(j25Var, z77Var, bgcVar, (byte) 1));
                return;
            default:
                hc2 hc2Var = j25Var.c;
                if (z77.E0(z77Var.k) == (-bgcVar.channel_id)) {
                    hc2Var.getDelegate().G(hc2Var, bgcVar.launch_msg_id, 0.0f, 0.0f, false);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", bgcVar.channel_id);
                bundle.putInt("message_id", bgcVar.launch_msg_id);
                LaunchActivity.R().presentFragment(new wu1(bundle));
                return;
        }
    }
}
