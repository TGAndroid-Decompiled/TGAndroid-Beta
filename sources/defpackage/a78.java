package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class a78 implements Runnable {
    public final byte a;
    public final PasscodeActivity b;

    public a78(PasscodeActivity passcodeActivity, byte b) {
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
                si4 si4Var = passcodeActivity.W;
                if (si4Var != null) {
                    bm.f3(si4Var);
                    passcodeActivity.W = null;
                }
                passcodeActivity.finishFragment();
                return;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                oc6 oc6Var = passcodeActivity.V;
                if (oc6Var != null) {
                    bm.f3(oc6Var);
                    passcodeActivity.V = null;
                    return;
                }
                return;
            case 3:
                a78 a78Var = new a78(passcodeActivity, (byte) 4);
                if (passcodeActivity.r0()) {
                    j = 150;
                } else {
                    j = 1000;
                }
                bm.g3(a78Var, j);
                return;
            case 4:
                if (passcodeActivity.r0()) {
                    for (zm2 zm2Var : passcodeActivity.n.f) {
                        zm2Var.B(0.0f);
                    }
                    return;
                }
                passcodeActivity.f.a(0.0f);
                return;
            case 5:
                passcodeActivity.S = false;
                bm.U3(passcodeActivity.r, false);
                return;
            default:
                passcodeActivity.y0();
                return;
        }
    }
}
