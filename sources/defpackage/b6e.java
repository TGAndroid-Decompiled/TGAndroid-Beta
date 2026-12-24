package defpackage;

import android.util.Log;
public final class b6e implements Runnable {
    public final byte a;
    public final p6e b;

    public b6e(p6e p6eVar, byte b) {
        this.a = b;
        this.b = p6eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p6e p6eVar = this.b;
        switch (b) {
            case 0:
                sr6 sr6Var = p6e.i;
                Log.i(sr6Var.a, sr6Var.d("transfer with type = %d has timed out", Integer.valueOf(p6eVar.e)));
                p6eVar.b(101);
                return;
            default:
                tld tldVar = new tld(p6eVar, (byte) 6);
                xsa xsaVar = p6eVar.f;
                zkf.h(xsaVar);
                xsaVar.a(tldVar);
                return;
        }
    }
}
