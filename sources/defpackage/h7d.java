package defpackage;

import org.telegram.utils.twidget.z;
public final class h7d implements Runnable {
    public final byte a;
    public final i7d b;

    public h7d(i7d i7dVar, byte b) {
        this.a = b;
        this.b = i7dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        i7d i7dVar = this.b;
        switch (b) {
            case 0:
                z zVar = i7dVar.e;
                if (zVar != null) {
                    zVar.f(i7dVar.w);
                    return;
                }
                return;
            default:
                z zVar2 = i7dVar.e;
                if (zVar2 != null) {
                    zVar2.f(i7dVar.w);
                    return;
                }
                return;
        }
    }
}
