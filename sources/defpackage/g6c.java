package defpackage;

import org.telegram.ui.ActionBar.e;
public final class g6c implements Runnable {
    public final byte a;
    public final l6c b;

    public g6c(l6c l6cVar, byte b) {
        this.a = b;
        this.b = l6cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l6c l6cVar = this.b;
        switch (b) {
            case 0:
                new ys8((e) l6cVar, 11, false).show();
                return;
            default:
                l6cVar.e.requestFocus();
                bm.H3(l6cVar.e);
                return;
        }
    }
}
