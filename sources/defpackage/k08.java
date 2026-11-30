package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class k08 implements Runnable {
    public final byte a;
    public final PasscodeActivity b;
    public final boolean c;

    public k08(PasscodeActivity passcodeActivity, boolean z, byte b) {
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
                    z66 z66Var = passcodeActivity.V;
                    if (z66Var != null) {
                        gl.d3(z66Var);
                        passcodeActivity.V = null;
                    }
                } else {
                    passcodeActivity.finishFragment();
                }
                ep7.e().k(51, new Object[0]);
                return;
            default:
                passcodeActivity.x.e(true, z);
                gl.r(passcodeActivity.U);
                return;
        }
    }
}
