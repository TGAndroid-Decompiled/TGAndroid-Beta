package defpackage;

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
public final class di4 implements Runnable {
    public final byte a;
    public final hi4 b;

    public di4(hi4 hi4Var, byte b) {
        this.a = b;
        this.b = hi4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        hi4 hi4Var = this.b;
        switch (b) {
            case 0:
                hi4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                hi4Var.i = a.p();
                if (y21.a) {
                    tg4.b("start upload on slow network = " + hi4Var.i);
                }
                if (!hi4Var.i) {
                    i2 = 8;
                }
                while (i < i2) {
                    hi4Var.d();
                    i++;
                }
                hi4Var.e();
                return;
            case 1:
                SparseIntArray sparseIntArray = hi4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(hi4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                return;
            case 2:
                hi4Var.q.clear();
                return;
            default:
                hi4Var.e();
                return;
        }
    }
}
