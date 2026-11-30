package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class r18 implements Runnable {
    public final byte a;
    public final PasscodeActivity b;
    public final boolean c;

    public r18(PasscodeActivity passcodeActivity, boolean z, byte b) {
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
                    d86 d86Var = passcodeActivity.V;
                    if (d86Var != null) {
                        hl.d3(d86Var);
                        passcodeActivity.V = null;
                    }
                } else {
                    passcodeActivity.finishFragment();
                }
                lq7.e().k(51, new Object[0]);
                return;
            default:
                passcodeActivity.x.e(true, z);
                hl.r(passcodeActivity.U);
                return;
        }
    }
}
