package defpackage;

import org.telegram.ui.ActionBar.e;
public final class mf implements Runnable {
    public final byte a;
    public final ck b;
    public final de c;
    public final e d;

    public mf(ck ckVar, de deVar, e eVar, byte b) {
        this.a = b;
        this.b = ckVar;
        this.c = deVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        de deVar = this.c;
        ck ckVar = this.b;
        switch (b) {
            case 0:
                bm.g3(new mf(ckVar, deVar, eVar, (byte) 1));
                return;
            default:
                dk.b0(ckVar, deVar, eVar);
                return;
        }
    }
}
