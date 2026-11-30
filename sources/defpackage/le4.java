package defpackage;

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
public final class le4 implements Runnable {
    public final byte a;
    public final pe4 b;

    public le4(pe4 pe4Var, byte b) {
        this.a = b;
        this.b = pe4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        pe4 pe4Var = this.b;
        switch (b) {
            case 0:
                pe4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                pe4Var.i = a.p();
                if (g11.a) {
                    ed4.b("start upload on slow network = " + pe4Var.i);
                }
                if (!pe4Var.i) {
                    i2 = 8;
                }
                while (i < i2) {
                    pe4Var.d();
                    i++;
                }
                pe4Var.e();
                return;
            case 1:
                SparseIntArray sparseIntArray = pe4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(pe4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                return;
            case 2:
                pe4Var.q.clear();
                return;
            default:
                pe4Var.e();
                return;
        }
    }
}
