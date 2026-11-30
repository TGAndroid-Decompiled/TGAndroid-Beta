package defpackage;

import org.telegram.utils.twidget.z;
public final class e5d implements Runnable {
    public final byte a;
    public final f5d b;

    public e5d(f5d f5dVar, byte b) {
        this.a = b;
        this.b = f5dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f5d f5dVar = this.b;
        switch (b) {
            case 0:
                z zVar = f5dVar.e;
                if (zVar != null) {
                    zVar.f(f5dVar.w);
                    return;
                }
                return;
            default:
                z zVar2 = f5dVar.e;
                if (zVar2 != null) {
                    zVar2.f(f5dVar.w);
                    return;
                }
                return;
        }
    }
}
