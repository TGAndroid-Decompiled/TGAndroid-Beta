package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class h78 implements Runnable {
    public final byte a;
    public final PasscodeActivity b;
    public final boolean c;

    public h78(PasscodeActivity passcodeActivity, boolean z, byte b) {
        this.a = b;
        this.b = passcodeActivity;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        PasscodeActivity passcodeActivity = this.b;
        switch (b) {
            case 0:
                passcodeActivity.getMediaDataController().p();
                if (z) {
                    passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                    tc6 tc6Var = passcodeActivity.Y;
                    if (tc6Var != null) {
                        nm.h3(tc6Var);
                        passcodeActivity.Y = null;
                    }
                } else {
                    passcodeActivity.finishFragment();
                }
                yv7.e().k(53, new Object[0]);
                return;
            default:
                passcodeActivity.x.e(true, z);
                nm.r(passcodeActivity.X);
                return;
        }
    }
}
