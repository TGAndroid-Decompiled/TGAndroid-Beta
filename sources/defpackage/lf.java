package defpackage;

import org.telegram.ui.ActionBar.e;
public final class lf implements Runnable {
    public final byte a;
    public final bk b;
    public final ce c;
    public final e d;

    public lf(bk bkVar, ce ceVar, e eVar, byte b) {
        this.a = b;
        this.b = bkVar;
        this.c = ceVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        ce ceVar = this.c;
        bk bkVar = this.b;
        switch (b) {
            case 0:
                am.f3(new lf(bkVar, ceVar, eVar, (byte) 1));
                return;
            default:
                ck.b0(bkVar, ceVar, eVar);
                return;
        }
    }
}
