package defpackage;

import android.util.Log;
public final class oqd implements Runnable {
    public final byte a;
    public final drd b;

    public oqd(drd drdVar, byte b) {
        this.a = b;
        this.b = drdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        drd drdVar = this.b;
        switch (b) {
            case 0:
                zi6 zi6Var = drd.i;
                Log.i(zi6Var.a, zi6Var.d("transfer with type = %d has timed out", Integer.valueOf(drdVar.e)));
                drdVar.b(101);
                return;
            default:
                rgd rgdVar = new rgd(drdVar, (byte) 3);
                gha ghaVar = drdVar.f;
                r4f.h(ghaVar);
                ghaVar.a(rgdVar);
                return;
        }
    }
}
