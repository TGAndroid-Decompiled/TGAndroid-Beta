package defpackage;

import android.os.Bundle;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class r30 implements Runnable {
    public final byte a;
    public final a50 b;
    public final qh7 c;

    public r30(a50 a50Var, qh7 qh7Var, byte b) {
        this.a = b;
        this.b = a50Var;
        this.c = qh7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qh7 qh7Var = this.c;
        a50 a50Var = this.b;
        switch (b) {
            case 0:
                xp7 xp7Var = a50Var.o2;
                if (xp7Var != null) {
                    TLRPC.Document a = xp7Var.a();
                    xp7Var.c.remove(qh7Var);
                    if (xp7Var.a() != a) {
                        xp7Var.e();
                    }
                    if (a50Var.o2.c.isEmpty()) {
                        MediaController.x().j();
                        a50Var.dismiss();
                        return;
                    }
                    v28.f(a50Var.a).k(252, a50Var.o2);
                    return;
                }
                return;
            default:
                LaunchActivity launchActivity = a50Var.y2;
                int i = yuc.w0;
                int i2 = a50Var.a;
                if (i != i2) {
                    launchActivity.P0(i2);
                }
                Bundle bundle = new Bundle();
                long E0 = qh7.E0(qh7Var.k);
                if (im3.B(E0)) {
                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                } else if (im3.D(E0)) {
                    bundle.putLong("user_id", E0);
                } else {
                    TLRPC.Chat O0 = cq7.w1(a50Var.a).O0(Long.valueOf(-E0));
                    if (O0 != null && O0.migrated_to != null) {
                        bundle.putLong("migrated_to", E0);
                        E0 = -O0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -E0);
                }
                bundle.putInt("message_id", qh7Var.i1());
                v28.f(a50Var.a).k(4, new Object[0]);
                launchActivity.v0(new wx1(bundle), false, false);
                a50Var.dismiss();
                return;
        }
    }
}
