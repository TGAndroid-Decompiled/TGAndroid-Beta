package defpackage;

import org.telegram.utils.twidget.z;
public final class i6d implements Runnable {
    public final byte a;
    public final j6d b;

    public i6d(j6d j6dVar, byte b) {
        this.a = b;
        this.b = j6dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j6d j6dVar = this.b;
        switch (b) {
            case 0:
                z zVar = j6dVar.e;
                if (zVar != null) {
                    zVar.f(j6dVar.w);
                    return;
                }
                return;
            default:
                z zVar2 = j6dVar.e;
                if (zVar2 != null) {
                    zVar2.f(j6dVar.w);
                    return;
                }
                return;
        }
    }
}
