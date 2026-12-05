package defpackage;

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
public final class mg4 implements Runnable {
    public final byte a;
    public final qg4 b;

    public mg4(qg4 qg4Var, byte b) {
        this.a = b;
        this.b = qg4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        qg4 qg4Var = this.b;
        switch (b) {
            case 0:
                qg4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                qg4Var.i = a.p();
                if (e21.a) {
                    ef4.b("start upload on slow network = " + qg4Var.i);
                }
                if (!qg4Var.i) {
                    i2 = 8;
                }
                while (i < i2) {
                    qg4Var.d();
                    i++;
                }
                qg4Var.e();
                return;
            case 1:
                SparseIntArray sparseIntArray = qg4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(qg4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                return;
            case 2:
                qg4Var.q.clear();
                return;
            default:
                qg4Var.e();
                return;
        }
    }
}
