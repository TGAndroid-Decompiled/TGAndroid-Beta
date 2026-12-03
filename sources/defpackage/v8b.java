package defpackage;

import org.telegram.messenger.MediaController;
public final class v8b implements Runnable {
    public final byte a;
    public final e9b b;

    public v8b(e9b e9bVar, byte b) {
        this.a = b;
        this.b = e9bVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e9b e9bVar = this.b;
        switch (b) {
            case 0:
                etb etbVar = e9bVar.T;
                if (etbVar != null) {
                    e9bVar.T = null;
                    e9bVar.removeView(etbVar);
                    return;
                }
                return;
            default:
                c9b c9bVar = e9bVar.a0;
                if (c9bVar != null) {
                    if (c9bVar.r != null) {
                        MediaController.y().d(e9bVar.a0.r);
                        pe4.H(e9bVar.a).b(e9bVar.a0.b, false);
                        e9bVar.a0.getClass();
                    }
                    e9bVar.a0.a();
                    e9bVar.a0 = null;
                }
                e9bVar.e0.a();
                e9bVar.e0 = null;
                return;
        }
    }
}
