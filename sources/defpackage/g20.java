package defpackage;

import android.os.Bundle;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class g20 implements Runnable {
    public final byte a;
    public final p30 b;
    public final ab7 c;

    public g20(p30 p30Var, ab7 ab7Var, byte b) {
        this.a = b;
        this.b = p30Var;
        this.c = ab7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ab7 ab7Var = this.c;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                gj7 gj7Var = p30Var.l2;
                if (gj7Var != null) {
                    TLRPC.Document a = gj7Var.a();
                    gj7Var.c.remove(ab7Var);
                    if (gj7Var.a() != a) {
                        gj7Var.e();
                    }
                    if (p30Var.l2.c.isEmpty()) {
                        MediaController.y().j();
                        p30Var.dismiss();
                        return;
                    }
                    rv7.f(p30Var.a).k(249, p30Var.l2);
                    return;
                }
                return;
            default:
                LaunchActivity launchActivity = p30Var.v2;
                int i = dlc.t0;
                int i2 = p30Var.a;
                if (i != i2) {
                    launchActivity.N0(i2);
                }
                Bundle bundle = new Bundle();
                long B0 = ab7.B0(ab7Var.k);
                if (si3.B(B0)) {
                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                } else if (si3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    TLRPC.Chat M0 = lj7.s1(p30Var.a).M0(Long.valueOf(-B0));
                    if (M0 != null && M0.migrated_to != null) {
                        bundle.putLong("migrated_to", B0);
                        B0 = -M0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", ab7Var.f1());
                rv7.f(p30Var.a).k(4, new Object[0]);
                launchActivity.u0(new gw1(bundle), false, false);
                p30Var.dismiss();
                return;
        }
    }
}
