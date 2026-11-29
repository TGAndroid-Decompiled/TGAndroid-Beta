package defpackage;

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
public final class me4 implements Runnable {
    public final byte a;
    public final qe4 b;

    public me4(qe4 qe4Var, byte b) {
        this.a = b;
        this.b = qe4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        qe4 qe4Var = this.b;
        switch (b) {
            case 0:
                qe4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                qe4Var.i = a.p();
                if (f21.a) {
                    fd4.b("start upload on slow network = " + qe4Var.i);
                }
                if (!qe4Var.i) {
                    i2 = 8;
                }
                while (i < i2) {
                    qe4Var.d();
                    i++;
                }
                qe4Var.e();
                return;
            case 1:
                SparseIntArray sparseIntArray = qe4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(qe4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                return;
            case 2:
                qe4Var.q.clear();
                return;
            default:
                qe4Var.e();
                return;
        }
    }
}
