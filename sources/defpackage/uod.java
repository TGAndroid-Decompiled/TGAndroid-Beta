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
                ki6 ki6Var = ipd.i;
                Log.i(ki6Var.a, ki6Var.d("transfer with type = %d has timed out", Integer.valueOf(ipdVar.e)));
                ipdVar.b(101);
                return;
            default:
                wed wedVar = new wed(ipdVar, (byte) 3);
                ofa ofaVar = ipdVar.f;
                u2f.h(ofaVar);
                ofaVar.a(wedVar);
                return;
        }
    }
}
