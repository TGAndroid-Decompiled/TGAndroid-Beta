package defpackage;

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
public final class ag4 implements Runnable {
    public final byte a;
    public final eg4 b;

    public ag4(eg4 eg4Var, byte b) {
        this.a = b;
        this.b = eg4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        eg4 eg4Var = this.b;
        switch (b) {
            case 0:
                eg4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                eg4Var.i = a.p();
                if (n21.a) {
                    qe4.b("start upload on slow network = " + eg4Var.i);
                }
                if (!eg4Var.i) {
                    i2 = 8;
                }
                while (i < i2) {
                    eg4Var.d();
                    i++;
                }
                eg4Var.e();
                return;
            case 1:
                SparseIntArray sparseIntArray = eg4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(eg4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                return;
            case 2:
                eg4Var.q.clear();
                return;
            default:
                eg4Var.e();
                return;
        }
    }
}
