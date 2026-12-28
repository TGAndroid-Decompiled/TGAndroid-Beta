package defpackage;

import org.telegram.ui.m;
public final class qa8 implements Runnable {
    public final byte a;
    public final m b;

    public qa8(m mVar, byte b) {
        this.a = b;
        this.b = mVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m mVar = this.b;
        switch (b) {
            case 0:
                mVar.f[0].requestFocus();
                nm.J3(mVar.f[0]);
                return;
            case 1:
                if (mVar.h0 != null) {
                    mVar.I0();
                    mVar.h0 = null;
                    return;
                }
                return;
            case 2:
                mVar.q0();
                return;
            default:
                mVar.getMessagesController().h4 = null;
                if (mVar.j1 == 3 && !mVar.isFinishing()) {
                    mVar.j1 = 4;
                    mb8 mb8Var = mVar.d1;
                    if (mb8Var != null) {
                        mb8Var.d(4);
                    }
                    mVar.finishFragment();
                    return;
                } else if (mVar.j1 == 1 && !mVar.isFinishing()) {
                    mVar.finishFragment();
                    return;
                } else {
                    return;
                }
        }
    }
}
