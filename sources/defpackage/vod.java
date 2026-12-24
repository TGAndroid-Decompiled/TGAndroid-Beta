package defpackage;

import org.telegram.utils.twidget.z;
public final class vod implements Runnable {
    public final byte a;
    public final wod b;

    public vod(wod wodVar, byte b) {
        this.a = b;
        this.b = wodVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wod wodVar = this.b;
        switch (b) {
            case 0:
                z zVar = wodVar.e;
                if (zVar != null) {
                    zVar.f(wodVar.w);
                    return;
                }
                return;
            default:
                z zVar2 = wodVar.e;
                if (zVar2 != null) {
                    zVar2.f(wodVar.w);
                    return;
                }
                return;
        }
    }
}
