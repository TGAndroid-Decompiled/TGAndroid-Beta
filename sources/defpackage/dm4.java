package defpackage;

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
public final class dm4 implements Runnable {
    public final byte a;
    public final hm4 b;

    public dm4(hm4 hm4Var, byte b) {
        this.a = b;
        this.b = hm4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        hm4 hm4Var = this.b;
        switch (b) {
            case 0:
                hm4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                hm4Var.i = a.p();
                if (g41.a) {
                    tk4.b("start upload on slow network = " + hm4Var.i);
                }
                if (!hm4Var.i) {
                    i2 = 8;
                }
                while (i < i2) {
                    hm4Var.d();
                    i++;
                }
                hm4Var.e();
                return;
            case 1:
                SparseIntArray sparseIntArray = hm4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(hm4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                return;
            case 2:
                hm4Var.q.clear();
                return;
            default:
                hm4Var.e();
                return;
        }
    }
}
