package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class qd8 implements Runnable {
    public final byte a;
    public final PasscodeActivity b;

    public qd8(PasscodeActivity passcodeActivity, byte b) {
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
                passcodeActivity.n.postDelayed(passcodeActivity.W, 3000L);
                passcodeActivity.V = true;
                return;
            case 1:
                hm4 hm4Var = passcodeActivity.Z;
                if (hm4Var != null) {
                    cm.f3(hm4Var);
                    passcodeActivity.Z = null;
                }
                passcodeActivity.finishFragment();
                return;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                uh6 uh6Var = passcodeActivity.Y;
                if (uh6Var != null) {
                    cm.f3(uh6Var);
                    passcodeActivity.Y = null;
                    return;
                }
                return;
            case 3:
                qd8 qd8Var = new qd8(passcodeActivity, (byte) 4);
                if (passcodeActivity.x0()) {
                    j = 150;
                } else {
                    j = 1000;
                }
                cm.g3(qd8Var, j);
                return;
            case 4:
                if (passcodeActivity.x0()) {
                    for (co2 co2Var : passcodeActivity.n.f) {
                        co2Var.B(0.0f);
                    }
                    return;
                }
                passcodeActivity.f.a(0.0f);
                return;
            case 5:
                passcodeActivity.V = false;
                cm.U3(passcodeActivity.r, false);
                return;
            default:
                passcodeActivity.F0();
                return;
        }
    }
}
