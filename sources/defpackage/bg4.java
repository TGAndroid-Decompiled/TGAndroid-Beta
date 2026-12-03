package defpackage;

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
public final class bg4 implements Runnable {
    public final byte a;
    public final fg4 b;

    public bg4(fg4 fg4Var, byte b) {
        this.a = b;
        this.b = fg4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        fg4 fg4Var = this.b;
        switch (b) {
            case 0:
                fg4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                fg4Var.i = a.p();
                if (d21.a) {
                    ue4.b("start upload on slow network = " + fg4Var.i);
                }
                if (!fg4Var.i) {
                    i2 = 8;
                }
                while (i < i2) {
                    fg4Var.d();
                    i++;
                }
                fg4Var.e();
                return;
            case 1:
                SparseIntArray sparseIntArray = fg4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(fg4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                return;
            case 2:
                fg4Var.q.clear();
                return;
            default:
                fg4Var.e();
                return;
        }
    }
}
