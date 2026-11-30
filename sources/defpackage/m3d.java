package defpackage;

import org.telegram.utils.twidget.z;
public final class m3d implements Runnable {
    public final byte a;
    public final n3d b;

    public m3d(n3d n3dVar, byte b) {
        this.a = b;
        this.b = n3dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n3d n3dVar = this.b;
        switch (b) {
            case 0:
                z zVar = n3dVar.e;
                if (zVar != null) {
                    zVar.f(n3dVar.w);
                    return;
                }
                return;
            default:
                z zVar2 = n3dVar.e;
                if (zVar2 != null) {
                    zVar2.f(n3dVar.w);
                    return;
                }
                return;
        }
    }
}
