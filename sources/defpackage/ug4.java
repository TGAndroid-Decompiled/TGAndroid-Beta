package defpackage;

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
public final class ug4 implements Runnable {
    public final byte a;
    public final yg4 b;

    public ug4(yg4 yg4Var, byte b) {
        this.a = b;
        this.b = yg4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        yg4 yg4Var = this.b;
        switch (b) {
            case 0:
                yg4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                yg4Var.i = a.p();
                if (o21.a) {
                    mf4.b("start upload on slow network = " + yg4Var.i);
                }
                if (!yg4Var.i) {
                    i2 = 8;
                }
                while (i < i2) {
                    yg4Var.d();
                    i++;
                }
                yg4Var.e();
                return;
            case 1:
                SparseIntArray sparseIntArray = yg4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(yg4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                return;
            case 2:
                yg4Var.q.clear();
                return;
            default:
                yg4Var.e();
                return;
        }
    }
}
