package defpackage;

import android.os.Bundle;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class h20 implements Runnable {
    public final byte a;
    public final q30 b;
    public final pa7 c;

    public h20(q30 q30Var, pa7 pa7Var, byte b) {
        this.a = b;
        this.b = q30Var;
        this.c = pa7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pa7 pa7Var = this.c;
        q30 q30Var = this.b;
        switch (b) {
            case 0:
                si7 si7Var = q30Var.l2;
                if (si7Var != null) {
                    TLRPC.Document a = si7Var.a();
                    si7Var.c.remove(pa7Var);
                    if (si7Var.a() != a) {
                        si7Var.e();
                    }
                    if (q30Var.l2.c.isEmpty()) {
                        MediaController.z().k();
                        q30Var.dismiss();
                        return;
                    }
                    dv7.f(q30Var.a).k(249, q30Var.l2);
                    return;
                }
                return;
            default:
                LaunchActivity launchActivity = q30Var.v2;
                int i = njc.t0;
                int i2 = q30Var.a;
                if (i != i2) {
                    launchActivity.N0(i2);
                }
                Bundle bundle = new Bundle();
                long B0 = pa7.B0(pa7Var.k);
                if (gi3.B(B0)) {
                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                } else if (gi3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    TLRPC.Chat M0 = xi7.s1(q30Var.a).M0(Long.valueOf(-B0));
                    if (M0 != null && M0.migrated_to != null) {
                        bundle.putLong("migrated_to", B0);
                        B0 = -M0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", pa7Var.f1());
                dv7.f(q30Var.a).k(4, new Object[0]);
                launchActivity.u0(new kw1(bundle), false, false);
                q30Var.dismiss();
                return;
        }
    }
}
