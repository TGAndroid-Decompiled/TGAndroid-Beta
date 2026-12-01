package defpackage;

import org.telegram.utils.twidget.z;
public final class f6d implements Runnable {
    public final byte a;
    public final g6d b;

    public f6d(g6d g6dVar, byte b) {
        this.a = b;
        this.b = g6dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        g6d g6dVar = this.b;
        switch (b) {
            case 0:
                z zVar = g6dVar.e;
                if (zVar != null) {
                    zVar.f(g6dVar.w);
                    return;
                }
                return;
            default:
                z zVar2 = g6dVar.e;
                if (zVar2 != null) {
                    zVar2.f(g6dVar.w);
                    return;
                }
                return;
        }
    }
}
