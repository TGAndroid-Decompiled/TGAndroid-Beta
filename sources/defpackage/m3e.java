package defpackage;

import android.util.Log;
public final class m3e implements Runnable {
    public final byte a;
    public final a4e b;

    public m3e(a4e a4eVar, byte b) {
        this.a = b;
        this.b = a4eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a4e a4eVar = this.b;
        switch (b) {
            case 0:
                jq6 jq6Var = a4e.i;
                Log.i(jq6Var.a, jq6Var.d("transfer with type = %d has timed out", Integer.valueOf(a4eVar.e)));
                a4eVar.b(101);
                return;
            default:
                pf9 pf9Var = new pf9(a4eVar, (byte) 27);
                gra graVar = a4eVar.f;
                mif.h(graVar);
                graVar.a(pf9Var);
                return;
        }
    }
}
