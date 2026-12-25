package defpackage;

import android.os.Handler;
import j$.util.Objects;
public final class s3a implements Runnable {
    public final byte a;
    public final c4a b;
    public final y5a c;
    public final long d;

    public s3a(c4a c4aVar, y5a y5aVar, long j, byte b) {
        this.a = b;
        this.b = c4aVar;
        this.c = y5aVar;
        this.d = j;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                c4a c4aVar = this.b;
                c4aVar.c.post(new s3a(c4aVar, this.c, this.d, (byte) 1));
                return;
            default:
                c4a c4aVar2 = this.b;
                y5a y5aVar = this.c;
                long j = this.d;
                if (c4aVar2.V && c4aVar2.F == y5aVar) {
                    f4a f4aVar = c4aVar2.j;
                    f4aVar.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + c4a.y(j));
                    f6a f6aVar = (f6a) c4aVar2.k.b;
                    Handler handler = f6aVar.i;
                    mo4 mo4Var = f6aVar.d;
                    Objects.requireNonNull(mo4Var);
                    handler.post(new v5a(mo4Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
