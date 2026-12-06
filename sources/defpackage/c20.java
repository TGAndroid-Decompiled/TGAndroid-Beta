package defpackage;

import android.os.Bundle;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class c20 implements Runnable {
    public final byte a;
    public final l30 b;
    public final k97 c;

    public c20(l30 l30Var, k97 k97Var, byte b) {
        this.a = b;
        this.b = l30Var;
        this.c = k97Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k97 k97Var = this.c;
        l30 l30Var = this.b;
        switch (b) {
            case 0:
                lh7 lh7Var = l30Var.l2;
                if (lh7Var != null) {
                    TLRPC.Document a = lh7Var.a();
                    lh7Var.c.remove(k97Var);
                    if (lh7Var.a() != a) {
                        lh7Var.e();
                    }
                    if (l30Var.l2.c.isEmpty()) {
                        MediaController.z().k();
                        l30Var.dismiss();
                        return;
                    }
                    yt7.f(l30Var.a).k(249, l30Var.l2);
                    return;
                }
                return;
            default:
                LaunchActivity launchActivity = l30Var.v2;
                int i = uic.t0;
                int i2 = l30Var.a;
                if (i != i2) {
                    launchActivity.N0(i2);
                }
                Bundle bundle = new Bundle();
                long B0 = k97.B0(k97Var.k);
                if (ai3.B(B0)) {
                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                } else if (ai3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    TLRPC.Chat M0 = qh7.s1(l30Var.a).M0(Long.valueOf(-B0));
                    if (M0 != null && M0.migrated_to != null) {
                        bundle.putLong("migrated_to", B0);
                        B0 = -M0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", k97Var.f1());
                yt7.f(l30Var.a).k(4, new Object[0]);
                launchActivity.u0(new gw1(bundle), false, false);
                l30Var.dismiss();
                return;
        }
    }
}
