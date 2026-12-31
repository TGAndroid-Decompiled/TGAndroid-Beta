package defpackage;

import org.telegram.utils.twidget.z;
public final class v9g implements Runnable {
    public final byte a;
    public final w9g b;

    public v9g(w9g w9gVar, byte b) {
        this.a = b;
        this.b = w9gVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w9g w9gVar = this.b;
        switch (b) {
            case 0:
                z zVar = w9gVar.e;
                if (zVar != null) {
                    zVar.f(w9gVar.w);
                    return;
                }
                return;
            default:
                z zVar2 = w9gVar.e;
                if (zVar2 != null) {
                    zVar2.f(w9gVar.w);
                    return;
                }
                return;
        }
    }
}
