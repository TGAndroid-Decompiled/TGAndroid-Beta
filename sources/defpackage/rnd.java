package defpackage;

import android.util.Log;
public final class rnd implements Runnable {
    public final byte a;
    public final fod b;

    public rnd(fod fodVar, byte b) {
        this.a = b;
        this.b = fodVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fod fodVar = this.b;
        switch (b) {
            case 0:
                oh6 oh6Var = fod.i;
                Log.i(oh6Var.a, oh6Var.d("transfer with type = %d has timed out", Integer.valueOf(fodVar.e)));
                fodVar.b(101);
                return;
            default:
                fc9 fc9Var = new fc9(fodVar, (byte) 28);
                vea veaVar = fodVar.f;
                t1f.h(veaVar);
                veaVar.a(fc9Var);
                return;
        }
    }
}
