package defpackage;

import org.telegram.ui.p;
public final class c58 implements Runnable {
    public final byte a;
    public final p b;

    public c58(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 0:
                pVar.f[0].requestFocus();
                hl.F3(pVar.f[0]);
                return;
            case 1:
                if (pVar.e0 != null) {
                    pVar.z0();
                    pVar.e0 = null;
                    return;
                }
                return;
            case 2:
                pVar.h0();
                return;
            default:
                pVar.getMessagesController().c4 = null;
                if (pVar.g1 == 3 && !pVar.isFinishing()) {
                    pVar.g1 = 4;
                    g68 g68Var = pVar.a1;
                    if (g68Var != null) {
                        g68Var.c(4);
                    }
                    pVar.finishFragment();
                    return;
                } else if (pVar.g1 == 1 && !pVar.isFinishing()) {
                    pVar.finishFragment();
                    return;
                } else {
                    return;
                }
        }
    }
}
