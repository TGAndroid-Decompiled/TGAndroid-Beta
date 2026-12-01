package defpackage;

import org.telegram.ui.ActionBar.e;
public final class t2c implements Runnable {
    public final byte a;
    public final y2c b;

    public t2c(y2c y2cVar, byte b) {
        this.a = b;
        this.b = y2cVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y2c y2cVar = this.b;
        switch (b) {
            case 0:
                new kp8((e) y2cVar, 11, false).show();
                return;
            default:
                y2cVar.e.requestFocus();
                gl.F3(y2cVar.e);
                return;
        }
    }
}
