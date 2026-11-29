package defpackage;

import org.telegram.ui.ActionBar.e;
public final class sf implements Runnable {
    public final byte a;
    public final ik b;
    public final ie c;
    public final e d;

    public sf(ik ikVar, ie ieVar, e eVar, byte b) {
        this.a = b;
        this.b = ikVar;
        this.c = ieVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        ie ieVar = this.c;
        ik ikVar = this.b;
        switch (b) {
            case 0:
                hm.c3(new sf(ikVar, ieVar, eVar, (byte) 1));
                return;
            default:
                jk.b0(ikVar, ieVar, eVar);
                return;
        }
    }
}
