package defpackage;

import android.os.Handler;
import j$.util.Objects;
public final class m4a implements Runnable {
    public final byte a;
    public final w4a b;
    public final r6a c;
    public final long d;

    public m4a(w4a w4aVar, r6a r6aVar, long j, byte b) {
        this.a = b;
        this.b = w4aVar;
        this.c = r6aVar;
        this.d = j;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                w4a w4aVar = this.b;
                w4aVar.c.post(new m4a(w4aVar, this.c, this.d, (byte) 1));
                return;
            default:
                w4a w4aVar2 = this.b;
                r6a r6aVar = this.c;
                long j = this.d;
                if (w4aVar2.V && w4aVar2.F == r6aVar) {
                    z4a z4aVar = w4aVar2.j;
                    z4aVar.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + w4a.y(j));
                    y6a y6aVar = (y6a) w4aVar2.k.b;
                    Handler handler = y6aVar.i;
                    hk3 hk3Var = y6aVar.d;
                    Objects.requireNonNull(hk3Var);
                    handler.post(new o6a(hk3Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
