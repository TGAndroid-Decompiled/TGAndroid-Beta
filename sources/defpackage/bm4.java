package defpackage;

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
public final class bm4 implements Runnable {
    public final byte a;
    public final fm4 b;

    public bm4(fm4 fm4Var, byte b) {
        this.a = b;
        this.b = fm4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        fm4 fm4Var = this.b;
        switch (b) {
            case 0:
                fm4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                fm4Var.i = a.p();
                if (e41.a) {
                    rk4.b("start upload on slow network = " + fm4Var.i);
                }
                if (!fm4Var.i) {
                    i2 = 8;
                }
                while (i < i2) {
                    fm4Var.d();
                    i++;
                }
                fm4Var.e();
                return;
            case 1:
                SparseIntArray sparseIntArray = fm4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(fm4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                return;
            case 2:
                fm4Var.q.clear();
                return;
            default:
                fm4Var.e();
                return;
        }
    }
}
