package defpackage;

import org.telegram.ui.ActionBar.e;
public final class s4f implements Runnable {
    public final byte a;
    public final y4f b;

    public s4f(y4f y4fVar, byte b) {
        this.a = b;
        this.b = y4fVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y4f y4fVar = this.b;
        switch (b) {
            case 0:
                new gq8((e) y4fVar, 11, false).show();
                return;
            default:
                y4fVar.e.requestFocus();
                pm.J3(y4fVar.e);
                return;
        }
    }
}
