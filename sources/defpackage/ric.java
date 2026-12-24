package defpackage;

import org.telegram.ui.ActionBar.e;
public final class ric implements Runnable {
    public final byte a;
    public final wic b;

    public ric(wic wicVar, byte b) {
        this.a = b;
        this.b = wicVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wic wicVar = this.b;
        switch (b) {
            case 0:
                new z19((e) wicVar, 11, false).show();
                return;
            default:
                wicVar.e.requestFocus();
                cn.I3(wicVar.e);
                return;
        }
    }
}
