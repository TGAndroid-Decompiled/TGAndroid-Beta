package defpackage;

import org.telegram.ui.ActionBar.e;
public final class qe implements Runnable {
    public final byte a;
    public final hj b;
    public final hd c;
    public final e d;

    public qe(hj hjVar, hd hdVar, e eVar, byte b) {
        this.a = b;
        this.b = hjVar;
        this.c = hdVar;
        this.d = eVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e eVar = this.d;
        hd hdVar = this.c;
        hj hjVar = this.b;
        switch (b) {
            case 0:
                gl.d3(new qe(hjVar, hdVar, eVar, (byte) 1));
                return;
            default:
                ij.b0(hjVar, hdVar, eVar);
                return;
        }
    }
}
