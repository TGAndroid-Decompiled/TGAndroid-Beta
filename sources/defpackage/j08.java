package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class j08 implements Runnable {
    public final byte a;
    public final PasscodeActivity b;

    public j08(PasscodeActivity passcodeActivity, byte b) {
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
                pf4 pf4Var = passcodeActivity.W;
                if (pf4Var != null) {
                    gl.d3(pf4Var);
                    passcodeActivity.W = null;
                }
                passcodeActivity.finishFragment();
                return;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                z66 z66Var = passcodeActivity.V;
                if (z66Var != null) {
                    gl.d3(z66Var);
                    passcodeActivity.V = null;
                    return;
                }
                return;
            case 3:
                j08 j08Var = new j08(passcodeActivity, (byte) 4);
                if (passcodeActivity.o0()) {
                    j = 150;
                } else {
                    j = 1000;
                }
                gl.e3(j08Var, j);
                return;
            case 4:
                if (passcodeActivity.o0()) {
                    for (xk2 xk2Var : passcodeActivity.n.f) {
                        xk2Var.A(0.0f);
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
