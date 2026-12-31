package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class o48 implements Runnable {
    public final byte a;
    public final PasscodeActivity b;

    public o48(PasscodeActivity passcodeActivity, byte b) {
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
                hh4 hh4Var = passcodeActivity.Z;
                if (hh4Var != null) {
                    pm.h3(hh4Var);
                    passcodeActivity.Z = null;
                }
                passcodeActivity.finishFragment();
                return;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                j96 j96Var = passcodeActivity.Y;
                if (j96Var != null) {
                    pm.h3(j96Var);
                    passcodeActivity.Y = null;
                    return;
                }
                return;
            case 3:
                o48 o48Var = new o48(passcodeActivity, (byte) 4);
                if (passcodeActivity.x0()) {
                    j = 150;
                } else {
                    j = 1000;
                }
                pm.i3(o48Var, j);
                return;
            case 4:
                if (passcodeActivity.x0()) {
                    for (vk2 vk2Var : passcodeActivity.n.f) {
                        vk2Var.B(0.0f);
                    }
                    return;
                }
                passcodeActivity.f.a(0.0f);
                return;
            case 5:
                passcodeActivity.V = false;
                pm.W3(passcodeActivity.r, false);
                return;
            default:
                passcodeActivity.E0();
                return;
        }
    }
}
