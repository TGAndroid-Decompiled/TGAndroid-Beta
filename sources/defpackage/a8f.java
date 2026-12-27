package defpackage;

import org.telegram.utils.twidget.z;
public final class a8f implements Runnable {
    public final byte a;
    public final b8f b;

    public a8f(b8f b8fVar, byte b) {
        this.a = b;
        this.b = b8fVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b8f b8fVar = this.b;
        switch (b) {
            case 0:
                z zVar = b8fVar.e;
                if (zVar != null) {
                    zVar.f(b8fVar.w);
                    return;
                }
                return;
            default:
                z zVar2 = b8fVar.e;
                if (zVar2 != null) {
                    zVar2.f(b8fVar.w);
                    return;
                }
                return;
        }
    }
}
