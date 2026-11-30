package defpackage;

import org.telegram.ui.ActionBar.e;
public final class p1c implements Runnable {
    public final byte a;
    public final u1c b;

    public p1c(u1c u1cVar, byte b) {
        this.a = b;
        this.b = u1cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u1c u1cVar = this.b;
        switch (b) {
            case 0:
                new io8((e) u1cVar, 11, false).show();
                return;
            default:
                u1cVar.e.requestFocus();
                hl.F3(u1cVar.e);
                return;
        }
    }
}
