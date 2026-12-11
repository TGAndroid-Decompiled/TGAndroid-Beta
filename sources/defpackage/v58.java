package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class v58 implements Runnable {
    public final byte a;
    public final PasscodeActivity b;

    public v58(PasscodeActivity passcodeActivity, byte b) {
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
                ci4 ci4Var = passcodeActivity.W;
                if (ci4Var != null) {
                    am.f3(ci4Var);
                    passcodeActivity.W = null;
                }
                passcodeActivity.finishFragment();
                return;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                pb6 pb6Var = passcodeActivity.V;
                if (pb6Var != null) {
                    am.f3(pb6Var);
                    passcodeActivity.V = null;
                    return;
                }
                return;
            case 3:
                v58 v58Var = new v58(passcodeActivity, (byte) 4);
                if (passcodeActivity.r0()) {
                    j = 150;
                } else {
                    j = 1000;
                }
                am.g3(v58Var, j);
                return;
            case 4:
                if (passcodeActivity.r0()) {
                    for (nm2 nm2Var : passcodeActivity.n.f) {
                        nm2Var.B(0.0f);
                    }
                    return;
                }
                passcodeActivity.f.a(0.0f);
                return;
            case 5:
                passcodeActivity.S = false;
                am.U3(passcodeActivity.r, false);
                return;
            default:
                passcodeActivity.y0();
                return;
        }
    }
}
