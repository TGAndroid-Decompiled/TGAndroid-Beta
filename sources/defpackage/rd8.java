package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class rd8 implements Runnable {
    public final byte a;
    public final PasscodeActivity b;
    public final boolean c;

    public rd8(PasscodeActivity passcodeActivity, boolean z, byte b) {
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
                    uh6 uh6Var = passcodeActivity.Y;
                    if (uh6Var != null) {
                        cm.f3(uh6Var);
                        passcodeActivity.Y = null;
                    }
                } else {
                    passcodeActivity.finishFragment();
                }
                v18.e().k(53, new Object[0]);
                return;
            default:
                passcodeActivity.x.e(true, z);
                cm.r(passcodeActivity.X);
                return;
        }
    }
}
