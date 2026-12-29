package defpackage;

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
public final class ei4 implements Runnable {
    public final byte a;
    public final ii4 b;

    public ei4(ii4 ii4Var, byte b) {
        this.a = b;
        this.b = ii4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        ii4 ii4Var = this.b;
        switch (b) {
            case 0:
                ii4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                ii4Var.i = a.p();
                if (z21.a) {
                    ug4.b("start upload on slow network = " + ii4Var.i);
                }
                if (!ii4Var.i) {
                    i2 = 8;
                }
                while (i < i2) {
                    ii4Var.d();
                    i++;
                }
                ii4Var.e();
                return;
            case 1:
                SparseIntArray sparseIntArray = ii4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(ii4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                return;
            case 2:
                ii4Var.q.clear();
                return;
            default:
                ii4Var.e();
                return;
        }
    }
}
