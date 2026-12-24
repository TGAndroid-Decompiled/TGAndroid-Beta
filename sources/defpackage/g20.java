package defpackage;

import android.os.Bundle;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class g20 implements Runnable {
    public final byte a;
    public final p30 b;
    public final fc7 c;

    public g20(p30 p30Var, fc7 fc7Var, byte b) {
        this.a = b;
        this.b = p30Var;
        this.c = fc7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fc7 fc7Var = this.c;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                kk7 kk7Var = p30Var.l2;
                if (kk7Var != null) {
                    TLRPC.Document a = kk7Var.a();
                    kk7Var.c.remove(fc7Var);
                    if (kk7Var.a() != a) {
                        kk7Var.e();
                    }
                    if (p30Var.l2.c.isEmpty()) {
                        MediaController.y().j();
                        p30Var.dismiss();
                        return;
                    }
                    xw7.f(p30Var.a).k(252, p30Var.l2);
                    return;
                }
                return;
            default:
                LaunchActivity launchActivity = p30Var.v2;
                int i = znc.t0;
                int i2 = p30Var.a;
                if (i != i2) {
                    launchActivity.P0(i2);
                }
                Bundle bundle = new Bundle();
                long E0 = fc7.E0(fc7Var.k);
                if (qi3.B(E0)) {
                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                } else if (qi3.D(E0)) {
                    bundle.putLong("user_id", E0);
                } else {
                    TLRPC.Chat M0 = pk7.u1(p30Var.a).M0(Long.valueOf(-E0));
                    if (M0 != null && M0.migrated_to != null) {
                        bundle.putLong("migrated_to", E0);
                        E0 = -M0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -E0);
                }
                bundle.putInt("message_id", fc7Var.i1());
                xw7.f(p30Var.a).k(4, new Object[0]);
                launchActivity.v0(new zv1(bundle), false, false);
                p30Var.dismiss();
                return;
        }
    }
}
