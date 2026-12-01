package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class q28 implements Runnable {
    public final byte a;
    public final PasscodeActivity b;

    public q28(PasscodeActivity passcodeActivity, byte b) {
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
                nh4 nh4Var = passcodeActivity.W;
                if (nh4Var != null) {
                    gl.d3(nh4Var);
                    passcodeActivity.W = null;
                }
                passcodeActivity.finishFragment();
                return;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                z86 z86Var = passcodeActivity.V;
                if (z86Var != null) {
                    gl.d3(z86Var);
                    passcodeActivity.V = null;
                    return;
                }
                return;
            case 3:
                q28 q28Var = new q28(passcodeActivity, (byte) 4);
                if (passcodeActivity.p0()) {
                    j = 150;
                } else {
                    j = 1000;
                }
                gl.e3(q28Var, j);
                return;
            case 4:
                if (passcodeActivity.p0()) {
                    for (rl2 rl2Var : passcodeActivity.n.f) {
                        rl2Var.A(0.0f);
                    }
                    return;
                }
                passcodeActivity.f.a(0.0f);
                return;
            case 5:
                passcodeActivity.S = false;
                gl.S3(passcodeActivity.r, false);
                return;
            default:
                passcodeActivity.w0();
                return;
        }
    }
}
