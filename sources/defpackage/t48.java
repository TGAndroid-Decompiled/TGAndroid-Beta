package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class t48 implements Runnable {
    public final byte a;
    public final PasscodeActivity b;
    public final boolean c;

    public t48(PasscodeActivity passcodeActivity, boolean z, byte b) {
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
                passcodeActivity.getMediaDataController().o();
                if (z) {
                    passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                    fa6 fa6Var = passcodeActivity.V;
                    if (fa6Var != null) {
                        pl.e3(fa6Var);
                        passcodeActivity.V = null;
                    }
                } else {
                    passcodeActivity.finishFragment();
                }
                rt7.e().k(53, new Object[0]);
                return;
            default:
                passcodeActivity.x.e(true, z);
                pl.r(passcodeActivity.U);
                return;
        }
    }
}
