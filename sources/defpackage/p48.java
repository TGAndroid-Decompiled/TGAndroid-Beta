package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class p48 implements Runnable {
    public final byte a;
    public final PasscodeActivity b;
    public final boolean c;

    public p48(PasscodeActivity passcodeActivity, boolean z, byte b) {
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
                    j96 j96Var = passcodeActivity.Y;
                    if (j96Var != null) {
                        pm.h3(j96Var);
                        passcodeActivity.Y = null;
                    }
                } else {
                    passcodeActivity.finishFragment();
                }
                ws7.e().k(53, new Object[0]);
                return;
            default:
                passcodeActivity.x.e(true, z);
                pm.r(passcodeActivity.X);
                return;
        }
    }
}
