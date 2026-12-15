package defpackage;

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
public final class jh4 implements Runnable {
    public final byte a;
    public final nh4 b;

    public jh4(nh4 nh4Var, byte b) {
        this.a = b;
        this.b = nh4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        nh4 nh4Var = this.b;
        switch (b) {
            case 0:
                nh4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                nh4Var.i = a.p();
                if (o21.a) {
                    bg4.b("start upload on slow network = " + nh4Var.i);
                }
                if (!nh4Var.i) {
                    i2 = 8;
                }
                while (i < i2) {
                    nh4Var.d();
                    i++;
                }
                nh4Var.e();
                return;
            case 1:
                SparseIntArray sparseIntArray = nh4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(nh4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                return;
            case 2:
                nh4Var.q.clear();
                return;
            default:
                nh4Var.e();
                return;
        }
    }
}
