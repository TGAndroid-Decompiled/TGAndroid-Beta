package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class t88 implements Runnable {
    public final byte a;
    public final PasscodeActivity b;

    public t88(PasscodeActivity passcodeActivity, byte b) {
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
                pi4 pi4Var = passcodeActivity.W;
                if (pi4Var != null) {
                    bm.g3(pi4Var);
                    passcodeActivity.W = null;
                }
                passcodeActivity.finishFragment();
                return;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                cd6 cd6Var = passcodeActivity.V;
                if (cd6Var != null) {
                    bm.g3(cd6Var);
                    passcodeActivity.V = null;
                    return;
                }
                return;
            case 3:
                t88 t88Var = new t88(passcodeActivity, (byte) 4);
                if (passcodeActivity.r0()) {
                    j = 150;
                } else {
                    j = 1000;
                }
                bm.h3(t88Var, j);
                return;
            case 4:
                if (passcodeActivity.r0()) {
                    for (ym2 ym2Var : passcodeActivity.n.f) {
                        ym2Var.B(0.0f);
                    }
                    return;
                }
                passcodeActivity.f.a(0.0f);
                return;
            case 5:
                passcodeActivity.S = false;
                bm.V3(passcodeActivity.r, false);
                return;
            default:
                passcodeActivity.y0();
                return;
        }
    }
}
