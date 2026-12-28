package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class g78 implements Runnable {
    public final byte a;
    public final PasscodeActivity b;

    public g78(PasscodeActivity passcodeActivity, byte b) {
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
                mj4 mj4Var = passcodeActivity.Z;
                if (mj4Var != null) {
                    nm.h3(mj4Var);
                    passcodeActivity.Z = null;
                }
                passcodeActivity.finishFragment();
                return;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                tc6 tc6Var = passcodeActivity.Y;
                if (tc6Var != null) {
                    nm.h3(tc6Var);
                    passcodeActivity.Y = null;
                    return;
                }
                return;
            case 3:
                g78 g78Var = new g78(passcodeActivity, (byte) 4);
                if (passcodeActivity.y0()) {
                    j = 150;
                } else {
                    j = 1000;
                }
                nm.i3(g78Var, j);
                return;
            case 4:
                if (passcodeActivity.y0()) {
                    for (hm2 hm2Var : passcodeActivity.n.f) {
                        hm2Var.B(0.0f);
                    }
                    return;
                }
                passcodeActivity.f.a(0.0f);
                return;
            case 5:
                passcodeActivity.V = false;
                nm.W3(passcodeActivity.r, false);
                return;
            default:
                passcodeActivity.F0();
                return;
        }
    }
}
