package defpackage;

import android.util.Log;
public final class uod implements Runnable {
    public final byte a;
    public final ipd b;

    public uod(ipd ipdVar, byte b) {
        this.a = b;
        this.b = ipdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ipd ipdVar = this.b;
        switch (b) {
            case 0:
                ii6 ii6Var = ipd.i;
                Log.i(ii6Var.a, ii6Var.d("transfer with type = %d has timed out", Integer.valueOf(ipdVar.e)));
                ipdVar.b(101);
                return;
            default:
                wed wedVar = new wed(ipdVar, (byte) 3);
                nfa nfaVar = ipdVar.f;
                u2f.h(nfaVar);
                nfaVar.a(wedVar);
                return;
        }
    }
}
