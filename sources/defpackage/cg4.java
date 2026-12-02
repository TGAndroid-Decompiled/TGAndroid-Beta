package defpackage;

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
public final class cg4 implements Runnable {
    public final byte a;
    public final gg4 b;

    public cg4(gg4 gg4Var, byte b) {
        this.a = b;
        this.b = gg4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        gg4 gg4Var = this.b;
        switch (b) {
            case 0:
                gg4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                gg4Var.i = a.p();
                if (d21.a) {
                    ve4.b("start upload on slow network = " + gg4Var.i);
                }
                if (!gg4Var.i) {
                    i2 = 8;
                }
                while (i < i2) {
                    gg4Var.d();
                    i++;
                }
                gg4Var.e();
                return;
            case 1:
                SparseIntArray sparseIntArray = gg4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(gg4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                return;
            case 2:
                gg4Var.q.clear();
                return;
            default:
                gg4Var.e();
                return;
        }
    }
}
