package defpackage;

import org.telegram.ui.ActionBar.e;
public final class r09 implements Runnable {
    public final byte a;
    public final e b;
    public final oud c;

    public r09(e eVar, oud oudVar, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = oudVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oud oudVar = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                eVar.presentFragment(new e3g(eVar.getCurrentAccount(), oudVar.address));
                return;
            default:
                eVar.presentFragment(new e3g(eVar.getCurrentAccount(), oudVar.address));
                return;
        }
    }
}
