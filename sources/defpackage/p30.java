package defpackage;

import android.os.Bundle;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class p30 implements Runnable {
    public final byte a;
    public final y40 b;
    public final vh7 c;

    public p30(y40 y40Var, vh7 vh7Var, byte b) {
        this.a = b;
        this.b = y40Var;
        this.c = vh7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vh7 vh7Var = this.c;
        y40 y40Var = this.b;
        switch (b) {
            case 0:
                fq7 fq7Var = y40Var.o2;
                if (fq7Var != null) {
                    TLRPC.Document a = fq7Var.a();
                    fq7Var.c.remove(vh7Var);
                    if (fq7Var.a() != a) {
                        fq7Var.e();
                    }
                    if (y40Var.o2.c.isEmpty()) {
                        MediaController.x().j();
                        y40Var.dismiss();
                        return;
                    }
                    e38.f(y40Var.a).k(252, y40Var.o2);
                    return;
                }
                return;
            default:
                LaunchActivity launchActivity = y40Var.y2;
                int i = mfe.w0;
                int i2 = y40Var.a;
                if (i != i2) {
                    launchActivity.P0(i2);
                }
                Bundle bundle = new Bundle();
                long E0 = vh7.E0(vh7Var.k);
                if (dm3.B(E0)) {
                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                } else if (dm3.D(E0)) {
                    bundle.putLong("user_id", E0);
                } else {
                    TLRPC.Chat O0 = kq7.w1(y40Var.a).O0(Long.valueOf(-E0));
                    if (O0 != null && O0.migrated_to != null) {
                        bundle.putLong("migrated_to", E0);
                        E0 = -O0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -E0);
                }
                bundle.putInt("message_id", vh7Var.i1());
                e38.f(y40Var.a).k(4, new Object[0]);
                launchActivity.v0(new rx1(bundle), false, false);
                y40Var.dismiss();
                return;
        }
    }
}
