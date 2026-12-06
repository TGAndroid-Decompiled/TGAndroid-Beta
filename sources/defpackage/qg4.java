package defpackage;

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
public final class qg4 implements Runnable {
    public final byte a;
    public final ug4 b;

    public qg4(ug4 ug4Var, byte b) {
        this.a = b;
        this.b = ug4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        ug4 ug4Var = this.b;
        switch (b) {
            case 0:
                ug4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                ug4Var.i = a.p();
                if (j21.a) {
                    if4.b("start upload on slow network = " + ug4Var.i);
                }
                if (!ug4Var.i) {
                    i2 = 8;
                }
                while (i < i2) {
                    ug4Var.d();
                    i++;
                }
                ug4Var.e();
                return;
            case 1:
                SparseIntArray sparseIntArray = ug4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(ug4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                return;
            case 2:
                ug4Var.q.clear();
                return;
            default:
                ug4Var.e();
                return;
        }
    }
}
