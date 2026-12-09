package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class g68 implements Runnable {
    public final byte a;
    public final PasscodeActivity b;

    public g68(PasscodeActivity passcodeActivity, byte b) {
        this.a = b;
        this.b = passcodeActivity;
    }

    @Override
    public final void run() {
        long j;
        byte b = this.a;
        PasscodeActivity passcodeActivity = this.b;
        switch (b) {
            case 0:
                passcodeActivity.n.postDelayed(passcodeActivity.T, 3000L);
                passcodeActivity.S = true;
                return;
            case 1:
                di4 di4Var = passcodeActivity.W;
                if (di4Var != null) {
                    bm.f3(di4Var);
                    passcodeActivity.W = null;
                }
                passcodeActivity.finishFragment();
                return;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                qb6 qb6Var = passcodeActivity.V;
                if (qb6Var != null) {
                    bm.f3(qb6Var);
                    passcodeActivity.V = null;
                    return;
                }
                return;
            case 3:
                g68 g68Var = new g68(passcodeActivity, (byte) 4);
                if (passcodeActivity.q0()) {
                    j = 150;
                } else {
                    j = 1000;
                }
                bm.g3(g68Var, j);
                return;
            case 4:
                if (passcodeActivity.q0()) {
                    for (nm2 nm2Var : passcodeActivity.n.f) {
                        nm2Var.B(0.0f);
                    }
                    return;
                }
                passcodeActivity.f.a(0.0f);
                return;
            case 5:
                passcodeActivity.S = false;
                bm.U3(passcodeActivity.r, false);
                return;
            default:
                passcodeActivity.x0();
                return;
        }
    }
}
