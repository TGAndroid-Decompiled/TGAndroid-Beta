package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class l38 implements Runnable {
    public final byte a;
    public final PasscodeActivity b;
    public final boolean c;

    public l38(PasscodeActivity passcodeActivity, boolean z, byte b) {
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
                    u96 u96Var = passcodeActivity.V;
                    if (u96Var != null) {
                        ol.d3(u96Var);
                        passcodeActivity.V = null;
                    }
                } else {
                    passcodeActivity.finishFragment();
                }
                es7.e().k(51, new Object[0]);
                return;
            default:
                passcodeActivity.x.e(true, z);
                ol.r(passcodeActivity.U);
                return;
        }
    }
}
