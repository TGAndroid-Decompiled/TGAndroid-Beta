package defpackage;

import org.telegram.ui.ActionBar.e;
public final class a6c implements Runnable {
    public final byte a;
    public final f6c b;

    public a6c(f6c f6cVar, byte b) {
        this.a = b;
        this.b = f6cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        f6c f6cVar = this.b;
        switch (b) {
            case 0:
                new os8((e) f6cVar, 11, false).show();
                return;
            default:
                f6cVar.e.requestFocus();
                am.H3(f6cVar.e);
                return;
        }
    }
}
