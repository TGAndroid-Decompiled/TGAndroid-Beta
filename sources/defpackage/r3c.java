package defpackage;

import org.telegram.ui.ActionBar.e;
public final class r3c implements Runnable {
    public final byte a;
    public final w3c b;

    public r3c(w3c w3cVar, byte b) {
        this.a = b;
        this.b = w3cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w3c w3cVar = this.b;
        switch (b) {
            case 0:
                new dq8((e) w3cVar, 11, false).show();
                return;
            default:
                w3cVar.e.requestFocus();
                pl.G3(w3cVar.e);
                return;
        }
    }
}
