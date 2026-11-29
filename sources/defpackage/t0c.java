package defpackage;

import org.telegram.ui.ActionBar.e;
public final class t0c implements Runnable {
    public final byte a;
    public final y0c b;

    public t0c(y0c y0cVar, byte b) {
        this.a = b;
        this.b = y0cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y0c y0cVar = this.b;
        switch (b) {
            case 0:
                new jn8((e) y0cVar, 11, false).show();
                return;
            default:
                y0cVar.e.requestFocus();
                hm.E3(y0cVar.e);
                return;
        }
    }
}
