package defpackage;

import org.telegram.ui.ActionBar.e;
public final class use implements Runnable {
    public final byte a;
    public final zse b;

    public use(zse zseVar, byte b) {
        this.a = b;
        this.b = zseVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zse zseVar = this.b;
        switch (b) {
            case 0:
                new lt8((e) zseVar, 11, false).show();
                return;
            default:
                zseVar.e.requestFocus();
                nm.J3(zseVar.e);
                return;
        }
    }
}
