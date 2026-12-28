package defpackage;

import android.util.Log;
public final class ofg implements Runnable {
    public final byte a;
    public final dgg b;

    public ofg(dgg dggVar, byte b) {
        this.a = b;
        this.b = dggVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dgg dggVar = this.b;
        switch (b) {
            case 0:
                el6 el6Var = dgg.i;
                Log.i(el6Var.a, el6Var.d("transfer with type = %d has timed out", Integer.valueOf(dggVar.e)));
                dggVar.b(101);
                return;
            default:
                zfg zfgVar = new zfg(dggVar);
                hia hiaVar = dggVar.f;
                dvh.h(hiaVar);
                hiaVar.a(zfgVar);
                return;
        }
    }
}
