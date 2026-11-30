package defpackage;

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
public final class fe4 implements Runnable {
    public final byte a;
    public final je4 b;

    public fe4(je4 je4Var, byte b) {
        this.a = b;
        this.b = je4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        je4 je4Var = this.b;
        switch (b) {
            case 0:
                je4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                je4Var.i = a.p();
                if (g11.a) {
                    yc4.b("start upload on slow network = " + je4Var.i);
                }
                if (!je4Var.i) {
                    i2 = 8;
                }
                while (i < i2) {
                    je4Var.d();
                    i++;
                }
                je4Var.e();
                return;
            case 1:
                SparseIntArray sparseIntArray = je4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(je4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                return;
            case 2:
                je4Var.q.clear();
                return;
            default:
                je4Var.e();
                return;
        }
    }
}
