package defpackage;

import org.telegram.utils.twidget.z;
public final class p9d implements Runnable {
    public final byte a;
    public final q9d b;

    public p9d(q9d q9dVar, byte b) {
        this.a = b;
        this.b = q9dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q9d q9dVar = this.b;
        switch (b) {
            case 0:
                z zVar = q9dVar.e;
                if (zVar != null) {
                    zVar.f(q9dVar.w);
                    return;
                }
                return;
            default:
                z zVar2 = q9dVar.e;
                if (zVar2 != null) {
                    zVar2.f(q9dVar.w);
                    return;
                }
                return;
        }
    }
}
