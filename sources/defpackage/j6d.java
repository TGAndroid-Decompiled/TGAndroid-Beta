package defpackage;

import org.telegram.utils.twidget.z;
public final class j6d implements Runnable {
    public final byte a;
    public final k6d b;

    public j6d(k6d k6dVar, byte b) {
        this.a = b;
        this.b = k6dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k6d k6dVar = this.b;
        switch (b) {
            case 0:
                z zVar = k6dVar.e;
                if (zVar != null) {
                    zVar.f(k6dVar.w);
                    return;
                }
                return;
            default:
                z zVar2 = k6dVar.e;
                if (zVar2 != null) {
                    zVar2.f(k6dVar.w);
                    return;
                }
                return;
        }
    }
}
