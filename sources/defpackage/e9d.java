package defpackage;

import org.telegram.utils.twidget.z;
public final class e9d implements Runnable {
    public final byte a;
    public final f9d b;

    public e9d(f9d f9dVar, byte b) {
        this.a = b;
        this.b = f9dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f9d f9dVar = this.b;
        switch (b) {
            case 0:
                z zVar = f9dVar.e;
                if (zVar != null) {
                    zVar.f(f9dVar.w);
                    return;
                }
                return;
            default:
                z zVar2 = f9dVar.e;
                if (zVar2 != null) {
                    zVar2.f(f9dVar.w);
                    return;
                }
                return;
        }
    }
}
