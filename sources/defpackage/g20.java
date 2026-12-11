package defpackage;

import android.os.Bundle;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class g20 implements Runnable {
    public final byte a;
    public final p30 b;
    public final ca7 c;

    public g20(p30 p30Var, ca7 ca7Var, byte b) {
        this.a = b;
        this.b = p30Var;
        this.c = ca7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ca7 ca7Var = this.c;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                gi7 gi7Var = p30Var.l2;
                if (gi7Var != null) {
                    TLRPC.Document a = gi7Var.a();
                    gi7Var.c.remove(ca7Var);
                    if (gi7Var.a() != a) {
                        gi7Var.e();
                    }
                    if (p30Var.l2.c.isEmpty()) {
                        MediaController.y().j();
                        p30Var.dismiss();
                        return;
                    }
                    ru7.f(p30Var.a).k(249, p30Var.l2);
                    return;
                }
                return;
            default:
                LaunchActivity launchActivity = p30Var.v2;
                int i = djc.t0;
                int i2 = p30Var.a;
                if (i != i2) {
                    launchActivity.N0(i2);
                }
                Bundle bundle = new Bundle();
                long B0 = ca7.B0(ca7Var.k);
                if (fi3.B(B0)) {
                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                } else if (fi3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    TLRPC.Chat M0 = li7.s1(p30Var.a).M0(Long.valueOf(-B0));
                    if (M0 != null && M0.migrated_to != null) {
                        bundle.putLong("migrated_to", B0);
                        B0 = -M0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", ca7Var.f1());
                ru7.f(p30Var.a).k(4, new Object[0]);
                launchActivity.u0(new hw1(bundle), false, false);
                p30Var.dismiss();
                return;
        }
    }
}
