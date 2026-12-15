package defpackage;

import android.util.Log;
public final class ssd implements Runnable {
    public final byte a;
    public final gtd b;

    public ssd(gtd gtdVar, byte b) {
        this.a = b;
        this.b = gtdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gtd gtdVar = this.b;
        switch (b) {
            case 0:
                zk6 zk6Var = gtd.i;
                Log.i(zk6Var.a, zk6Var.d("transfer with type = %d has timed out", Integer.valueOf(gtdVar.e)));
                gtdVar.b(101);
                return;
            default:
                uz8 uz8Var = new uz8(gtdVar, (byte) 29);
                dja djaVar = gtdVar.f;
                z6f.h(djaVar);
                djaVar.a(uz8Var);
                return;
        }
    }
}
