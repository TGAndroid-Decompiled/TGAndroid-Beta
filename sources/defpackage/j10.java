package defpackage;

import android.os.Bundle;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class j10 implements Runnable {
    public final byte a;
    public final s20 b;
    public final a87 c;

    public j10(s20 s20Var, a87 a87Var, byte b) {
        this.a = b;
        this.b = s20Var;
        this.c = a87Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a87 a87Var = this.c;
        s20 s20Var = this.b;
        switch (b) {
            case 0:
                ag7 ag7Var = s20Var.l2;
                if (ag7Var != null) {
                    TLRPC.Document a = ag7Var.a();
                    ag7Var.c.remove(a87Var);
                    if (ag7Var.a() != a) {
                        ag7Var.e();
                    }
                    if (s20Var.l2.c.isEmpty()) {
                        MediaController.z().k();
                        s20Var.dismiss();
                        return;
                    }
                    nr7.f(s20Var.a).k(247, s20Var.l2);
                    return;
                }
                return;
            default:
                LaunchActivity launchActivity = s20Var.v2;
                int i = bgc.t0;
                int i2 = s20Var.a;
                if (i != i2) {
                    launchActivity.N0(i2);
                }
                Bundle bundle = new Bundle();
                long B0 = a87.B0(a87Var.k);
                if (bh3.B(B0)) {
                    bundle.putInt("enc_id", (int) (B0 & 4294967295L));
                } else if (bh3.D(B0)) {
                    bundle.putLong("user_id", B0);
                } else {
                    TLRPC.Chat M0 = fg7.s1(s20Var.a).M0(Long.valueOf(-B0));
                    if (M0 != null && M0.migrated_to != null) {
                        bundle.putLong("migrated_to", B0);
                        B0 = -M0.migrated_to.channel_id;
                    }
                    bundle.putLong("chat_id", -B0);
                }
                bundle.putInt("message_id", a87Var.e1());
                nr7.f(s20Var.a).k(4, new Object[0]);
                launchActivity.u0(new ov1(bundle), false, false);
                s20Var.dismiss();
                return;
        }
    }
}
