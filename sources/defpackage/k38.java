package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class k38 implements Runnable {
    public final byte a;
    public final PasscodeActivity b;

    public k38(PasscodeActivity passcodeActivity, byte b) {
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
                ji4 ji4Var = passcodeActivity.W;
                if (ji4Var != null) {
                    pl.e3(ji4Var);
                    passcodeActivity.W = null;
                }
                passcodeActivity.finishFragment();
                return;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                v96 v96Var = passcodeActivity.V;
                if (v96Var != null) {
                    pl.e3(v96Var);
                    passcodeActivity.V = null;
                    return;
                }
                return;
            case 3:
                k38 k38Var = new k38(passcodeActivity, (byte) 4);
                if (passcodeActivity.q0()) {
                    j = 150;
                } else {
                    j = 1000;
                }
                pl.f3(k38Var, j);
                return;
            case 4:
                if (passcodeActivity.q0()) {
                    for (fm2 fm2Var : passcodeActivity.n.f) {
                        fm2Var.B(0.0f);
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
