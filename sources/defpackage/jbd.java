package defpackage;

import org.telegram.utils.twidget.z;
public final class jbd implements Runnable {
    public final byte a;
    public final kbd b;

    public jbd(kbd kbdVar, byte b) {
        this.a = b;
        this.b = kbdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kbd kbdVar = this.b;
        switch (b) {
            case 0:
                z zVar = kbdVar.e;
                if (zVar != null) {
                    zVar.f(kbdVar.w);
                    return;
                }
                return;
            default:
                z zVar2 = kbdVar.e;
                if (zVar2 != null) {
                    zVar2.f(kbdVar.w);
                    return;
                }
                return;
        }
    }
}
