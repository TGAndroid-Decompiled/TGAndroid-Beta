package defpackage;

import org.telegram.ui.ActionBar.e;
public final class ff implements Runnable {
    public final byte a;
    public final wj b;
    public final wd c;
    public final e d;

    public ff(wj wjVar, wd wdVar, e eVar, byte b) {
        this.a = b;
        this.b = wjVar;
        this.c = wdVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        wd wdVar = this.c;
        wj wjVar = this.b;
        switch (b) {
            case 0:
                ul.e3(new ff(wjVar, wdVar, eVar, (byte) 1));
                return;
            default:
                xj.b0(wjVar, wdVar, eVar);
                return;
        }
    }
}
