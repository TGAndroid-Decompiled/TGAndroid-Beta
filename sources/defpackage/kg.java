package defpackage;

import org.telegram.ui.ActionBar.e;
public final class kg implements Runnable {
    public final byte a;
    public final rk b;
    public final bf c;
    public final e d;

    public kg(rk rkVar, bf bfVar, e eVar, byte b) {
        this.a = b;
        this.b = rkVar;
        this.c = bfVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        bf bfVar = this.c;
        rk rkVar = this.b;
        switch (b) {
            case 0:
                pm.h3(new kg(rkVar, bfVar, eVar, (byte) 1));
                return;
            default:
                sk.b0(rkVar, bfVar, eVar);
                return;
        }
    }
}
