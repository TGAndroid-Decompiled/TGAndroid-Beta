package defpackage;

import android.util.Log;
public final class ard implements Runnable {
    public final byte a;
    public final prd b;

    public ard(prd prdVar, byte b) {
        this.a = b;
        this.b = prdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        prd prdVar = this.b;
        switch (b) {
            case 0:
                dk6 dk6Var = prd.i;
                Log.i(dk6Var.a, dk6Var.d("transfer with type = %d has timed out", Integer.valueOf(prdVar.e)));
                prdVar.b(101);
                return;
            default:
                lrd lrdVar = new lrd(prdVar);
                tha thaVar = prdVar.f;
                f5f.h(thaVar);
                thaVar.a(lrdVar);
                return;
        }
    }
}
