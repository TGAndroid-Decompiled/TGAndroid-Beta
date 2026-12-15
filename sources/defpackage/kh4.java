package defpackage;

import android.util.SparseIntArray;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
public final class kh4 implements Runnable {
    public final byte a;
    public final oh4 b;

    public kh4(oh4 oh4Var, byte b) {
        this.a = b;
        this.b = oh4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 0;
        int i2 = 1;
        oh4 oh4Var = this.b;
        switch (b) {
            case 0:
                oh4Var.L = a.b.getSharedPreferences("uploadinfo", 0);
                oh4Var.i = a.p();
                if (o21.a) {
                    cg4.b("start upload on slow network = " + oh4Var.i);
                }
                if (!oh4Var.i) {
                    i2 = 8;
                }
                while (i < i2) {
                    oh4Var.d();
                    i++;
                }
                oh4Var.e();
                return;
            case 1:
                SparseIntArray sparseIntArray = oh4Var.p;
                while (i < sparseIntArray.size()) {
                    ConnectionsManager.getInstance(oh4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    i++;
                }
                return;
            case 2:
                oh4Var.q.clear();
                return;
            default:
                oh4Var.e();
                return;
        }
    }
}
