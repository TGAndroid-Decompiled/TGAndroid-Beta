package defpackage;

import android.util.Log;
public final class pwd implements Runnable {
    public final byte a;
    public final dxd b;

    public pwd(dxd dxdVar, byte b) {
        this.a = b;
        this.b = dxdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dxd dxdVar = this.b;
        switch (b) {
            case 0:
                ql6 ql6Var = dxd.i;
                Log.i(ql6Var.a, ql6Var.d("transfer with type = %d has timed out", Integer.valueOf(dxdVar.e)));
                dxdVar.b(101);
                return;
            default:
                oq9 oq9Var = new oq9(dxdVar, (byte) 21);
                fla flaVar = dxdVar.f;
                raf.h(flaVar);
                flaVar.a(oq9Var);
                return;
        }
    }
}
