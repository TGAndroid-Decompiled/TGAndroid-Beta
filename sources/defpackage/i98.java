package defpackage;

import org.telegram.ui.p;
public final class i98 implements Runnable {
    public final byte a;
    public final p b;

    public i98(p pVar, byte b) {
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
                am.H3(pVar.f[0]);
                return;
            case 1:
                if (pVar.e0 != null) {
                    pVar.B0();
                    pVar.e0 = null;
                    return;
                }
                return;
            case 2:
                pVar.j0();
                return;
            default:
                pVar.getMessagesController().e4 = null;
                if (pVar.g1 == 3 && !pVar.isFinishing()) {
                    pVar.g1 = 4;
                    la8 la8Var = pVar.a1;
                    if (la8Var != null) {
                        la8Var.d(4);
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
