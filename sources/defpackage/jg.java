package defpackage;

import org.telegram.ui.ActionBar.e;
public final class jg implements Runnable {
    public final byte a;
    public final pk b;
    public final ze c;
    public final e d;

    public jg(pk pkVar, ze zeVar, e eVar, byte b) {
        this.a = b;
        this.b = pkVar;
        this.c = zeVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        ze zeVar = this.c;
        pk pkVar = this.b;
        switch (b) {
            case 0:
                nm.h3(new jg(pkVar, zeVar, eVar, (byte) 1));
                return;
            default:
                qk.b0(pkVar, zeVar, eVar);
                return;
        }
    }
}
