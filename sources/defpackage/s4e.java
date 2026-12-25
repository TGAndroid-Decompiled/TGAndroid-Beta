package defpackage;

import android.util.Log;
public final class s4e implements Runnable {
    public final byte a;
    public final g5e b;

    public s4e(g5e g5eVar, byte b) {
        this.a = b;
        this.b = g5eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g5e g5eVar = this.b;
        switch (b) {
            case 0:
                pr6 pr6Var = g5e.i;
                Log.i(pr6Var.a, pr6Var.d("transfer with type = %d has timed out", Integer.valueOf(g5eVar.e)));
                g5eVar.b(101);
                return;
            default:
                kkd kkdVar = new kkd(g5eVar, (byte) 6);
                xra xraVar = g5eVar.f;
                rjf.h(xraVar);
                xraVar.a(kkdVar);
                return;
        }
    }
}
