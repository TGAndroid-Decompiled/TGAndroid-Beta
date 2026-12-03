package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class j38 implements Runnable {
    public final byte a;
    public final PasscodeActivity b;

    public j38(PasscodeActivity passcodeActivity, byte b) {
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
                ii4 ii4Var = passcodeActivity.W;
                if (ii4Var != null) {
                    ol.d3(ii4Var);
                    passcodeActivity.W = null;
                }
                passcodeActivity.finishFragment();
                return;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                t96 t96Var = passcodeActivity.V;
                if (t96Var != null) {
                    ol.d3(t96Var);
                    passcodeActivity.V = null;
                    return;
                }
                return;
            case 3:
                j38 j38Var = new j38(passcodeActivity, (byte) 4);
                if (passcodeActivity.q0()) {
                    j = 150;
                } else {
                    j = 1000;
                }
                ol.e3(j38Var, j);
                return;
            case 4:
                if (passcodeActivity.q0()) {
                    for (em2 em2Var : passcodeActivity.n.f) {
                        em2Var.B(0.0f);
                    }
                    return;
                }
                passcodeActivity.f.a(0.0f);
                return;
            case 5:
                passcodeActivity.S = false;
                ol.S3(passcodeActivity.r, false);
                return;
            default:
                passcodeActivity.x0();
                return;
        }
    }
}
