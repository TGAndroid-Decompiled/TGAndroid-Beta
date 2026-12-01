package defpackage;

import android.view.View;
public final class euc implements Runnable {
    public final byte a;
    public final iuc b;

    public euc(iuc iucVar, byte b) {
        this.a = b;
        this.b = iucVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iuc iucVar = this.b;
        switch (b) {
            case 0:
                rl1 rl1Var = iucVar.a;
                if (rl1Var.getParent() instanceof View) {
                    ((View) rl1Var.getParent()).invalidate();
                    return;
                }
                return;
            default:
                iucVar.p();
                return;
        }
    }
}
