package defpackage;

import org.telegram.ui.ActionBar.e;
public final class q3c implements Runnable {
    public final byte a;
    public final v3c b;

    public q3c(v3c v3cVar, byte b) {
        this.a = b;
        this.b = v3cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v3c v3cVar = this.b;
        switch (b) {
            case 0:
                new cq8((e) v3cVar, 11, false).show();
                return;
            default:
                v3cVar.e.requestFocus();
                ol.F3(v3cVar.e);
                return;
        }
    }
}
