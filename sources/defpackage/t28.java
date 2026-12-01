package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class t28 implements Runnable {
    public final byte a;
    public final PasscodeActivity b;

    public t28(PasscodeActivity passcodeActivity, byte b) {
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
                oh4 oh4Var = passcodeActivity.W;
                if (oh4Var != null) {
                    gl.d3(oh4Var);
                    passcodeActivity.W = null;
                }
                passcodeActivity.finishFragment();
                return;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                a96 a96Var = passcodeActivity.V;
                if (a96Var != null) {
                    gl.d3(a96Var);
                    passcodeActivity.V = null;
                    return;
                }
                return;
            case 3:
                t28 t28Var = new t28(passcodeActivity, (byte) 4);
                if (passcodeActivity.p0()) {
                    j = 150;
                } else {
                    j = 1000;
                }
                gl.e3(t28Var, j);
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
