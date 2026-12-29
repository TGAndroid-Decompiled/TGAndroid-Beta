package defpackage;

import android.os.Bundle;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class a30 implements Runnable {
    public final byte a;
    public final j40 b;
    public final dc7 c;

    public a30(j40 j40Var, dc7 dc7Var, byte b) {
        this.a = b;
        this.b = j40Var;
        this.c = dc7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dc7 dc7Var = this.c;
        j40 j40Var = this.b;
        switch (b) {
            case 0:
                hk7 hk7Var = j40Var.o2;
                if (hk7Var != null) {
                    TLRPC.Document a = hk7Var.a();
                    hk7Var.c.remove(dc7Var);
                    if (hk7Var.a() != a) {
                        hk7Var.e();
                    }
                    if (j40Var.o2.c.isEmpty()) {
                        MediaController.x().j();
                        j40Var.dismiss();
                        return;
                    }
                    ex7.f(j40Var.a).k(252, j40Var.o2);
                    return;
                }
                return;
            default:
                LaunchActivity launchActivity = j40Var.y2;
                int i = t9f.w0;
                int i2 = j40Var.a;
                if (i != i2) {
                    launchActivity.P0(i2);
                }
                Bundle bundle = new Bundle();
                long E0 = dc7.E0(dc7Var.k);
                if (gj3.B(E0)) {
                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                } else if (gj3.D(E0)) {
                    bundle.putLong("user_id", E0);
                } else {
                    bxb O0 = mk7.w1(j40Var.a).O0(Long.valueOf(-E0));
                    if (O0 != null && O0.migrated_to != null) {
                        bundle.putLong("migrated_to", E0);
                        E0 = -O0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -E0);
                }
                bundle.putInt("message_id", dc7Var.j1());
                ex7.f(j40Var.a).k(4, new Object[0]);
                launchActivity.v0(new yv1(bundle), false, false);
                j40Var.dismiss();
                return;
        }
    }
}
