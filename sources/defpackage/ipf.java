package defpackage;

import android.util.Log;
public final class ipf implements Runnable {
    public final byte a;
    public final wpf b;

    public ipf(wpf wpfVar, byte b) {
        this.a = b;
        this.b = wpfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wpf wpfVar = this.b;
        switch (b) {
            case 0:
                lr6 lr6Var = wpf.i;
                Log.i(lr6Var.a, lr6Var.d("transfer with type = %d has timed out", Integer.valueOf(wpfVar.e)));
                wpfVar.b(101);
                return;
            default:
                rff rffVar = new rff(wpfVar, (byte) 3);
                psa psaVar = wpfVar.f;
                g4h.h(psaVar);
                psaVar.a(rffVar);
                return;
        }
    }
}
