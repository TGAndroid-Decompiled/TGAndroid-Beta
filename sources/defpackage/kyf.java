package defpackage;

import org.telegram.utils.twidget.z;
public final class kyf implements Runnable {
    public final byte a;
    public final lyf b;

    public kyf(lyf lyfVar, byte b) {
        this.a = b;
        this.b = lyfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lyf lyfVar = this.b;
        switch (b) {
            case 0:
                z zVar = lyfVar.e;
                if (zVar != null) {
                    zVar.f(lyfVar.w);
                    return;
                }
                return;
            default:
                z zVar2 = lyfVar.e;
                if (zVar2 != null) {
                    zVar2.f(lyfVar.w);
                    return;
                }
                return;
        }
    }
}
