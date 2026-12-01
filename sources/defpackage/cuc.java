package defpackage;

import android.view.View;
public final class cuc implements Runnable {
    public final byte a;
    public final guc b;

    public cuc(guc gucVar, byte b) {
        this.a = b;
        this.b = gucVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        guc gucVar = this.b;
        switch (b) {
            case 0:
                rl1 rl1Var = gucVar.a;
                if (rl1Var.getParent() instanceof View) {
                    ((View) rl1Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                gucVar.p();
                return;
        }
    }
}
