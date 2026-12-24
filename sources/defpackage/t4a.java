package defpackage;

import android.os.Handler;
import j$.util.Objects;
public final class t4a implements Runnable {
    public final byte a;
    public final d5a b;
    public final y6a c;
    public final long d;

    public t4a(d5a d5aVar, y6a y6aVar, long j, byte b) {
        this.a = b;
        this.b = d5aVar;
        this.c = y6aVar;
        this.d = j;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                d5a d5aVar = this.b;
                d5aVar.c.post(new t4a(d5aVar, this.c, this.d, (byte) 1));
                return;
            default:
                d5a d5aVar2 = this.b;
                y6a y6aVar = this.c;
                long j = this.d;
                if (d5aVar2.V && d5aVar2.F == y6aVar) {
                    g5a g5aVar = d5aVar2.j;
                    g5aVar.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + d5a.y(j));
                    f7a f7aVar = (f7a) d5aVar2.k.b;
                    Handler handler = f7aVar.i;
                    oo4 oo4Var = f7aVar.d;
                    Objects.requireNonNull(oo4Var);
                    handler.post(new v6a(oo4Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
