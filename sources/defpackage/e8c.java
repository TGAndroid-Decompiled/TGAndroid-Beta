package defpackage;

import org.telegram.ui.ActionBar.e;
public final class e8c implements Runnable {
    public final byte a;
    public final j8c b;

    public e8c(j8c j8cVar, byte b) {
        this.a = b;
        this.b = j8cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j8c j8cVar = this.b;
        switch (b) {
            case 0:
                new ut8((e) j8cVar, 11, false).show();
                return;
            default:
                j8cVar.e.requestFocus();
                bm.H3(j8cVar.e);
                return;
        }
    }
}
