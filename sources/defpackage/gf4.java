package defpackage;

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
public final class gf4 implements Runnable {
    public final byte a;
    public final kf4 b;

    public gf4(kf4 kf4Var, byte b) {
        this.a = b;
        this.b = kf4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        kf4 kf4Var = this.b;
        switch (b) {
            case 0:
                kf4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                kf4Var.i = a.p();
                if (r11.a) {
                    zd4.b("start upload on slow network = " + kf4Var.i);
                }
                if (!kf4Var.i) {
                    i2 = 8;
                }
                while (i < i2) {
                    kf4Var.d();
                    i++;
                }
                kf4Var.e();
                return;
            case 1:
                SparseIntArray sparseIntArray = kf4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(kf4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                return;
            case 2:
                kf4Var.q.clear();
                return;
            default:
                kf4Var.e();
                return;
        }
    }
}
