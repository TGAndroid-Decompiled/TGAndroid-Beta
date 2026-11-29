package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class v08 implements Runnable {
    public final byte a;
    public final PasscodeActivity b;
    public final boolean c;

    public v08(PasscodeActivity passcodeActivity, boolean z, byte b) {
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
                    u76 u76Var = passcodeActivity.V;
                    if (u76Var != null) {
                        hm.c3(u76Var);
                        passcodeActivity.V = null;
                    }
                } else {
                    passcodeActivity.finishFragment();
                }
                op7.e().k(51, new Object[0]);
                return;
            default:
                passcodeActivity.x.e(true, z);
                hm.r(passcodeActivity.U);
                return;
        }
    }
}
