package defpackage;

import org.telegram.ui.ActionBar.e;
public final class m5c implements Runnable {
    public final byte a;
    public final r5c b;

    public m5c(r5c r5cVar, byte b) {
        this.a = b;
        this.b = r5cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r5c r5cVar = this.b;
        switch (b) {
            case 0:
                new tr8((e) r5cVar, 11, false).show();
                return;
            default:
                r5cVar.e.requestFocus();
                ul.G3(r5cVar.e);
                return;
        }
    }
}
