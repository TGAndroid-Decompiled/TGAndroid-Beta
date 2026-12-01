package defpackage;

import android.util.Log;
public final class vnd implements Runnable {
    public final byte a;
    public final jod b;

    public vnd(jod jodVar, byte b) {
        this.a = b;
        this.b = jodVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jod jodVar = this.b;
        switch (b) {
            case 0:
                oh6 oh6Var = jod.i;
                Log.i(oh6Var.a, oh6Var.d("transfer with type = %d has timed out", Integer.valueOf(jodVar.e)));
                jodVar.b(101);
                return;
            default:
                jc9 jc9Var = new jc9(jodVar, (byte) 28);
                zea zeaVar = jodVar.f;
                x1f.h(zeaVar);
                zeaVar.a(jc9Var);
                return;
        }
    }
}
