package defpackage;

import org.telegram.ui.ActionBar.e;
public final class ng implements Runnable {
    public final byte a;
    public final dl b;
    public final ef c;
    public final e d;

    public ng(dl dlVar, ef efVar, e eVar, byte b) {
        this.a = b;
        this.b = dlVar;
        this.c = efVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        ef efVar = this.c;
        dl dlVar = this.b;
        switch (b) {
            case 0:
                cn.g3(new ng(dlVar, efVar, eVar, (byte) 1));
                return;
            default:
                el.b0(dlVar, efVar, eVar);
                return;
        }
    }
}
