package defpackage;

import android.util.Log;
public final class qmd implements Runnable {
    public final byte a;
    public final end b;

    public qmd(end endVar, byte b) {
        this.a = b;
        this.b = endVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        end endVar = this.b;
        switch (b) {
            case 0:
                rg6 rg6Var = end.i;
                Log.i(rg6Var.a, rg6Var.d("transfer with type = %d has timed out", Integer.valueOf(endVar.e)));
                endVar.b(101);
                return;
            default:
                ucd ucdVar = new ucd(endVar, (byte) 3);
                uda udaVar = endVar.f;
                r0f.h(udaVar);
                udaVar.a(ucdVar);
                return;
        }
    }
}
