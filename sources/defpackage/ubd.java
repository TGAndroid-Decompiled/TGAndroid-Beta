package defpackage;

import org.telegram.utils.twidget.z;
public final class ubd implements Runnable {
    public final byte a;
    public final vbd b;

    public ubd(vbd vbdVar, byte b) {
        this.a = b;
        this.b = vbdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vbd vbdVar = this.b;
        switch (b) {
            case 0:
                z zVar = vbdVar.e;
                if (zVar != null) {
                    zVar.f(vbdVar.w);
                    return;
                }
                return;
            default:
                z zVar2 = vbdVar.e;
                if (zVar2 != null) {
                    zVar2.f(vbdVar.w);
                    return;
                }
                return;
        }
    }
}
