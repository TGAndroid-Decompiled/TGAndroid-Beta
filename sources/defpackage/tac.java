package defpackage;

import org.telegram.ui.ActionBar.e;
public final class tac implements Runnable {
    public final byte a;
    public final yac b;

    public tac(yac yacVar, byte b) {
        this.a = b;
        this.b = yacVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yac yacVar = this.b;
        switch (b) {
            case 0:
                new lv8((e) yacVar, 11, false).show();
                return;
            default:
                yacVar.e.requestFocus();
                bm.I3(yacVar.e);
                return;
        }
    }
}
