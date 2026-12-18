package defpackage;

import android.os.Handler;
import j$.util.Objects;
public final class e3a implements Runnable {
    public final byte a;
    public final o3a b;
    public final k5a c;
    public final long d;

    public e3a(o3a o3aVar, k5a k5aVar, long j, byte b) {
        this.a = b;
        this.b = o3aVar;
        this.c = k5aVar;
        this.d = j;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                o3a o3aVar = this.b;
                o3aVar.c.post(new e3a(o3aVar, this.c, this.d, (byte) 1));
                return;
            default:
                o3a o3aVar2 = this.b;
                k5a k5aVar = this.c;
                long j = this.d;
                if (o3aVar2.V && o3aVar2.F == k5aVar) {
                    r3a r3aVar = o3aVar2.j;
                    r3aVar.b("camera switch first preview frame: path=DUAL_ACTIVE, totalElapsedMs=" + o3a.y(j));
                    r5a r5aVar = (r5a) o3aVar2.k.b;
                    Handler handler = r5aVar.i;
                    kn4 kn4Var = r5aVar.d;
                    Objects.requireNonNull(kn4Var);
                    handler.post(new h5a(kn4Var, (byte) 0));
                    return;
                }
                return;
        }
    }
}
