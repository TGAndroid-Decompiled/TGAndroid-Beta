package defpackage;

import org.telegram.ui.m;
public final class r78 implements Runnable {
    public final byte a;
    public final m b;

    public r78(m mVar, byte b) {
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
                pm.J3(mVar.f[0]);
                return;
            case 1:
                if (mVar.h0 != null) {
                    mVar.I0();
                    mVar.h0 = null;
                    return;
                }
                return;
            case 2:
                mVar.p0();
                return;
            default:
                mVar.getMessagesController().h4 = null;
                if (mVar.j1 == 3 && !mVar.isFinishing()) {
                    mVar.j1 = 4;
                    r88 r88Var = mVar.d1;
                    if (r88Var != null) {
                        r88Var.d(4);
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
