package defpackage;

import android.util.Log;
public final class und implements Runnable {
    public final byte a;
    public final iod b;

    public und(iod iodVar, byte b) {
        this.a = b;
        this.b = iodVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iod iodVar = this.b;
        switch (b) {
            case 0:
                ph6 ph6Var = iod.i;
                Log.i(ph6Var.a, ph6Var.d("transfer with type = %d has timed out", Integer.valueOf(iodVar.e)));
                iodVar.b(101);
                return;
            default:
                ic9 ic9Var = new ic9(iodVar, (byte) 28);
                yea yeaVar = iodVar.f;
                w1f.h(yeaVar);
                yeaVar.a(ic9Var);
                return;
        }
    }
}
