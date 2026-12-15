package defpackage;

import org.telegram.utils.twidget.z;
public final class sbd implements Runnable {
    public final byte a;
    public final tbd b;

    public sbd(tbd tbdVar, byte b) {
        this.a = b;
        this.b = tbdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tbd tbdVar = this.b;
        switch (b) {
            case 0:
                z zVar = tbdVar.e;
                if (zVar != null) {
                    zVar.f(tbdVar.w);
                    return;
                }
                return;
            default:
                z zVar2 = tbdVar.e;
                if (zVar2 != null) {
                    zVar2.f(tbdVar.w);
                    return;
                }
                return;
        }
    }
}
