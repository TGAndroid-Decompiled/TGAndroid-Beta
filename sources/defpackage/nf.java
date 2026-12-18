package defpackage;

import org.telegram.ui.ActionBar.e;
public final class nf implements Runnable {
    public final byte a;
    public final dk b;
    public final ee c;
    public final e d;

    public nf(dk dkVar, ee eeVar, e eVar, byte b) {
        this.a = b;
        this.b = dkVar;
        this.c = eeVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        ee eeVar = this.c;
        dk dkVar = this.b;
        switch (b) {
            case 0:
                cm.f3(new nf(dkVar, eeVar, eVar, (byte) 1));
                return;
            default:
                ek.b0(dkVar, eeVar, eVar);
                return;
        }
    }
}
