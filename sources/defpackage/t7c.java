package defpackage;

import org.telegram.ui.ActionBar.e;
public final class t7c implements Runnable {
    public final byte a;
    public final y7c b;

    public t7c(y7c y7cVar, byte b) {
        this.a = b;
        this.b = y7cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y7c y7cVar = this.b;
        switch (b) {
            case 0:
                new ot8((e) y7cVar, 11, false).show();
                return;
            default:
                y7cVar.e.requestFocus();
                bm.H3(y7cVar.e);
                return;
        }
    }
}
