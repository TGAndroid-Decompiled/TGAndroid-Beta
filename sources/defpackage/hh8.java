package defpackage;

import org.telegram.ui.p;
public final class hh8 implements Runnable {
    public final byte a;
    public final p b;

    public hh8(p pVar, byte b) {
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
                cm.H3(pVar.f[0]);
                return;
            case 1:
                if (pVar.h0 != null) {
                    pVar.I0();
                    pVar.h0 = null;
                    return;
                }
                return;
            case 2:
                pVar.p0();
                return;
            default:
                pVar.getMessagesController().h4 = null;
                if (pVar.j1 == 3 && !pVar.isFinishing()) {
                    pVar.j1 = 4;
                    ki8 ki8Var = pVar.d1;
                    if (ki8Var != null) {
                        ki8Var.c(4);
                    }
                    pVar.finishFragment();
                    return;
                } else if (pVar.j1 == 1 && !pVar.isFinishing()) {
                    pVar.finishFragment();
                    return;
                } else {
                    return;
                }
        }
    }
}
