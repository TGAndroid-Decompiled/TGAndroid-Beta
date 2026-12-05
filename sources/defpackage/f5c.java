package defpackage;

import org.telegram.ui.ActionBar.e;
public final class f5c implements Runnable {
    public final byte a;
    public final k5c b;

    public f5c(k5c k5cVar, byte b) {
        this.a = b;
        this.b = k5cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k5c k5cVar = this.b;
        switch (b) {
            case 0:
                new mr8((e) k5cVar, 11, false).show();
                return;
            default:
                k5cVar.e.requestFocus();
                pl.G3(k5cVar.e);
                return;
        }
    }
}
