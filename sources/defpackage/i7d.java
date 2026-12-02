package defpackage;

import org.telegram.utils.twidget.z;
public final class i7d implements Runnable {
    public final byte a;
    public final j7d b;

    public i7d(j7d j7dVar, byte b) {
        this.a = b;
        this.b = j7dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j7d j7dVar = this.b;
        switch (b) {
            case 0:
                z zVar = j7dVar.e;
                if (zVar != null) {
                    zVar.f(j7dVar.w);
                    return;
                }
                return;
            default:
                z zVar2 = j7dVar.e;
                if (zVar2 != null) {
                    zVar2.f(j7dVar.w);
                    return;
                }
                return;
        }
    }
}
