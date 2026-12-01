package defpackage;

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
public final class hf4 implements Runnable {
    public final byte a;
    public final lf4 b;

    public hf4(lf4 lf4Var, byte b) {
        this.a = b;
        this.b = lf4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        lf4 lf4Var = this.b;
        switch (b) {
            case 0:
                lf4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                lf4Var.i = a.p();
                if (r11.a) {
                    ae4.b("start upload on slow network = " + lf4Var.i);
                }
                if (!lf4Var.i) {
                    i2 = 8;
                }
                while (i < i2) {
                    lf4Var.d();
                    i++;
                }
                lf4Var.e();
                return;
            case 1:
                SparseIntArray sparseIntArray = lf4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(lf4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                return;
            case 2:
                lf4Var.q.clear();
                return;
            default:
                lf4Var.e();
                return;
        }
    }
}
