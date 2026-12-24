package defpackage;

import org.telegram.utils.twidget.z;
public final class efd implements Runnable {
    public final byte a;
    public final ffd b;

    public efd(ffd ffdVar, byte b) {
        this.a = b;
        this.b = ffdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ffd ffdVar = this.b;
        switch (b) {
            case 0:
                z zVar = ffdVar.e;
                if (zVar != null) {
                    zVar.f(ffdVar.w);
                    return;
                }
                return;
            default:
                z zVar2 = ffdVar.e;
                if (zVar2 != null) {
                    zVar2.f(ffdVar.w);
                    return;
                }
                return;
        }
    }
}
