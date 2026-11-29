package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class u08 implements Runnable {
    public final byte a;
    public final PasscodeActivity b;

    public u08(PasscodeActivity passcodeActivity, byte b) {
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
                vf4 vf4Var = passcodeActivity.W;
                if (vf4Var != null) {
                    hm.c3(vf4Var);
                    passcodeActivity.W = null;
                }
                passcodeActivity.finishFragment();
                return;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                u76 u76Var = passcodeActivity.V;
                if (u76Var != null) {
                    hm.c3(u76Var);
                    passcodeActivity.V = null;
                    return;
                }
                return;
            case 3:
                u08 u08Var = new u08(passcodeActivity, (byte) 4);
                if (passcodeActivity.q0()) {
                    j = 150;
                } else {
                    j = 1000;
                }
                hm.d3(u08Var, j);
                return;
            case 4:
                if (passcodeActivity.q0()) {
                    for (vl2 vl2Var : passcodeActivity.n.f) {
                        vl2Var.A(0.0f);
                    }
                    return;
                }
                passcodeActivity.f.a(0.0f);
                return;
            case 5:
                passcodeActivity.S = false;
                hm.R3(passcodeActivity.r, false);
                return;
            default:
                passcodeActivity.x0();
                return;
        }
    }
}
