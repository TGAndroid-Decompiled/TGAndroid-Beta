package defpackage;

import org.telegram.utils.twidget.z;
public final class e2g implements Runnable {
    public final byte a;
    public final f2g b;

    public e2g(f2g f2gVar, byte b) {
        this.a = b;
        this.b = f2gVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f2g f2gVar = this.b;
        switch (b) {
            case 0:
                z zVar = f2gVar.e;
                if (zVar != null) {
                    zVar.f(f2gVar.w);
                    return;
                }
                return;
            default:
                z zVar2 = f2gVar.e;
                if (zVar2 != null) {
                    zVar2.f(f2gVar.w);
                    return;
                }
                return;
        }
    }
}
