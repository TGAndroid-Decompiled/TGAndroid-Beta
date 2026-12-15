package defpackage;

import org.telegram.ui.ActionBar.e;
public final class a8c implements Runnable {
    public final byte a;
    public final f8c b;

    public a8c(f8c f8cVar, byte b) {
        this.a = b;
        this.b = f8cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f8c f8cVar = this.b;
        switch (b) {
            case 0:
                new rt8((e) f8cVar, 11, false).show();
                return;
            default:
                f8cVar.e.requestFocus();
                bm.H3(f8cVar.e);
                return;
        }
    }
}
