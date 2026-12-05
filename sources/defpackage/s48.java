package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class s48 implements Runnable {
    public final byte a;
    public final PasscodeActivity b;

    public s48(PasscodeActivity passcodeActivity, byte b) {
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
                vh4 vh4Var = passcodeActivity.W;
                if (vh4Var != null) {
                    pl.e3(vh4Var);
                    passcodeActivity.W = null;
                }
                passcodeActivity.finishFragment();
                return;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                fa6 fa6Var = passcodeActivity.V;
                if (fa6Var != null) {
                    pl.e3(fa6Var);
                    passcodeActivity.V = null;
                    return;
                }
                return;
            case 3:
                s48 s48Var = new s48(passcodeActivity, (byte) 4);
                if (passcodeActivity.q0()) {
                    j = 150;
                } else {
                    j = 1000;
                }
                pl.f3(s48Var, j);
                return;
            case 4:
                if (passcodeActivity.q0()) {
                    for (em2 em2Var : passcodeActivity.n.f) {
                        em2Var.B(0.0f);
                    }
                    return;
                }
                passcodeActivity.f.a(0.0f);
                return;
            case 5:
                passcodeActivity.S = false;
                pl.T3(passcodeActivity.r, false);
                return;
            default:
                passcodeActivity.x0();
                return;
        }
    }
}
