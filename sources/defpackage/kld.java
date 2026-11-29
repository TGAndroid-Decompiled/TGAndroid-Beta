package defpackage;

import android.util.Log;
public final class kld implements Runnable {
    public final byte a;
    public final yld b;

    public kld(yld yldVar, byte b) {
        this.a = b;
        this.b = yldVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yld yldVar = this.b;
        switch (b) {
            case 0:
                hg6 hg6Var = yld.i;
                Log.i(hg6Var.a, hg6Var.d("transfer with type = %d has timed out", Integer.valueOf(yldVar.e)));
                yldVar.b(101);
                return;
            default:
                obd obdVar = new obd(yldVar, (byte) 3);
                uca ucaVar = yldVar.f;
                hze.h(ucaVar);
                ucaVar.a(obdVar);
                return;
        }
    }
}
