package defpackage;

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
public final class hh4 implements Runnable {
    public final byte a;
    public final lh4 b;

    public hh4(lh4 lh4Var, byte b) {
        this.a = b;
        this.b = lh4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        lh4 lh4Var = this.b;
        switch (b) {
            case 0:
                lh4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                lh4Var.i = a.p();
                if (l21.a) {
                    zf4.b("start upload on slow network = " + lh4Var.i);
                }
                if (!lh4Var.i) {
                    i2 = 8;
                }
                while (i < i2) {
                    lh4Var.d();
                    i++;
                }
                lh4Var.e();
                return;
            case 1:
                SparseIntArray sparseIntArray = lh4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(lh4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                return;
            case 2:
                lh4Var.q.clear();
                return;
            default:
                lh4Var.e();
                return;
        }
    }
}
