package defpackage;

import android.os.Bundle;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class q20 implements Runnable {
    public final byte a;
    public final z30 b;
    public final ug7 c;

    public q20(z30 z30Var, ug7 ug7Var, byte b) {
        this.a = b;
        this.b = z30Var;
        this.c = ug7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ug7 ug7Var = this.c;
        z30 z30Var = this.b;
        switch (b) {
            case 0:
                zo7 zo7Var = z30Var.o2;
                if (zo7Var != null) {
                    TLRPC.Document a = zo7Var.a();
                    zo7Var.c.remove(ug7Var);
                    if (zo7Var.a() != a) {
                        zo7Var.e();
                    }
                    if (z30Var.o2.c.isEmpty()) {
                        MediaController.x().j();
                        z30Var.dismiss();
                        return;
                    }
                    v18.f(z30Var.a).k(249, z30Var.o2);
                    return;
                }
                return;
            default:
                LaunchActivity launchActivity = z30Var.y2;
                int i = ztc.w0;
                int i2 = z30Var.a;
                if (i != i2) {
                    launchActivity.N0(i2);
                }
                Bundle bundle = new Bundle();
                long B0 = ug7.B0(ug7Var.k);
                if (gl3.B(B0)) {
                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                } else if (gl3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    TLRPC.Chat M0 = ep7.s1(z30Var.a).M0(Long.valueOf(-B0));
                    if (M0 != null && M0.migrated_to != null) {
                        bundle.putLong("migrated_to", B0);
                        B0 = -M0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", ug7Var.f1());
                v18.f(z30Var.a).k(4, new Object[0]);
                launchActivity.u0(new zw1(bundle), false, false);
                z30Var.dismiss();
                return;
        }
    }
}
