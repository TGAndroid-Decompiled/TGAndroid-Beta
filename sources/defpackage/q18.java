package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class q18 implements Runnable {
    public final byte a;
    public final PasscodeActivity b;

    public q18(PasscodeActivity passcodeActivity, byte b) {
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
                    hl.d3(vf4Var);
                    passcodeActivity.W = null;
                }
                passcodeActivity.finishFragment();
                return;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                d86 d86Var = passcodeActivity.V;
                if (d86Var != null) {
                    hl.d3(d86Var);
                    passcodeActivity.V = null;
                    return;
                }
                return;
            case 3:
                q18 q18Var = new q18(passcodeActivity, (byte) 4);
                if (passcodeActivity.p0()) {
                    j = 150;
                } else {
                    j = 1000;
                }
                hl.e3(q18Var, j);
                return;
            case 4:
                if (passcodeActivity.p0()) {
                    for (yk2 yk2Var : passcodeActivity.n.f) {
                        yk2Var.A(0.0f);
                    }
                    return;
                }
                passcodeActivity.f.a(0.0f);
                return;
            case 5:
                passcodeActivity.S = false;
                hl.S3(passcodeActivity.r, false);
                return;
            default:
                passcodeActivity.w0();
                return;
        }
    }
}
