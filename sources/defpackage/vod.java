package defpackage;

import android.util.Log;
public final class vod implements Runnable {
    public final byte a;
    public final jpd b;

    public vod(jpd jpdVar, byte b) {
        this.a = b;
        this.b = jpdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jpd jpdVar = this.b;
        switch (b) {
            case 0:
                ji6 ji6Var = jpd.i;
                Log.i(ji6Var.a, ji6Var.d("transfer with type = %d has timed out", Integer.valueOf(jpdVar.e)));
                jpdVar.b(101);
                return;
            default:
                xed xedVar = new xed(jpdVar, (byte) 3);
                ofa ofaVar = jpdVar.f;
                v2f.h(ofaVar);
                ofaVar.a(xedVar);
                return;
        }
    }
}
