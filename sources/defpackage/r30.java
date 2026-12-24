package defpackage;

import android.os.Bundle;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class r30 implements Runnable {
    public final byte a;
    public final a50 b;
    public final fi7 c;

    public r30(a50 a50Var, fi7 fi7Var, byte b) {
        this.a = b;
        this.b = a50Var;
        this.c = fi7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fi7 fi7Var = this.c;
        a50 a50Var = this.b;
        switch (b) {
            case 0:
                kq7 kq7Var = a50Var.o2;
                if (kq7Var != null) {
                    TLRPC.Document a = kq7Var.a();
                    kq7Var.c.remove(fi7Var);
                    if (kq7Var.a() != a) {
                        kq7Var.e();
                    }
                    if (a50Var.o2.c.isEmpty()) {
                        MediaController.x().j();
                        a50Var.dismiss();
                        return;
                    }
                    j38.f(a50Var.a).k(252, a50Var.o2);
                    return;
                }
                return;
            default:
                LaunchActivity launchActivity = a50Var.y2;
                int i = hwc.w0;
                int i2 = a50Var.a;
                if (i != i2) {
                    launchActivity.P0(i2);
                }
                Bundle bundle = new Bundle();
                long E0 = fi7.E0(fi7Var.k);
                if (km3.B(E0)) {
                    bundle.putInt("enc_id", (int) (E0 & 4294967295L));
                } else if (km3.D(E0)) {
                    bundle.putLong("user_id", E0);
                } else {
                    TLRPC.Chat N0 = pq7.v1(a50Var.a).N0(Long.valueOf(-E0));
                    if (N0 != null && N0.migrated_to != null) {
                        bundle.putLong("migrated_to", E0);
                        E0 = -N0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -E0);
                }
                bundle.putInt("message_id", fi7Var.i1());
                j38.f(a50Var.a).k(4, new Object[0]);
                launchActivity.v0(new yx1(bundle), false, false);
                a50Var.dismiss();
                return;
        }
    }
}
