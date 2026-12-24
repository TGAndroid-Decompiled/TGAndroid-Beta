package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class ff8 implements Runnable {
    public final byte a;
    public final PasscodeActivity b;

    public ff8(PasscodeActivity passcodeActivity, byte b) {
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
                ln4 ln4Var = passcodeActivity.Z;
                if (ln4Var != null) {
                    cn.g3(ln4Var);
                    passcodeActivity.Z = null;
                }
                passcodeActivity.finishFragment();
                return;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                dj6 dj6Var = passcodeActivity.Y;
                if (dj6Var != null) {
                    cn.g3(dj6Var);
                    passcodeActivity.Y = null;
                    return;
                }
                return;
            case 3:
                ff8 ff8Var = new ff8(passcodeActivity, (byte) 4);
                if (passcodeActivity.y0()) {
                    j = 150;
                } else {
                    j = 1000;
                }
                cn.h3(ff8Var, j);
                return;
            case 4:
                if (passcodeActivity.y0()) {
                    for (ep2 ep2Var : passcodeActivity.n.f) {
                        ep2Var.B(0.0f);
                    }
                    return;
                }
                passcodeActivity.f.a(0.0f);
                return;
            case 5:
                passcodeActivity.V = false;
                cn.V3(passcodeActivity.r, false);
                return;
            default:
                passcodeActivity.F0();
                return;
        }
    }
}
