package defpackage;

import org.telegram.ui.ActionBar.e;
public final class i0c implements Runnable {
    public final byte a;
    public final n0c b;

    public i0c(n0c n0cVar, byte b) {
        this.a = b;
        this.b = n0cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n0c n0cVar = this.b;
        switch (b) {
            case 0:
                new an8((e) n0cVar, 11, false).show();
                return;
            default:
                n0cVar.e.requestFocus();
                gl.F3(n0cVar.e);
                return;
        }
    }
}
