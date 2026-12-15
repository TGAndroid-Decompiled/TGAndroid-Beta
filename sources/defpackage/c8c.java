package defpackage;

import org.telegram.ui.ActionBar.e;
public final class c8c implements Runnable {
    public final byte a;
    public final h8c b;

    public c8c(h8c h8cVar, byte b) {
        this.a = b;
        this.b = h8cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        h8c h8cVar = this.b;
        switch (b) {
            case 0:
                new st8((e) h8cVar, 11, false).show();
                return;
            default:
                h8cVar.e.requestFocus();
                bm.H3(h8cVar.e);
                return;
        }
    }
}
