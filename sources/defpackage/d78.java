package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class d78 implements Runnable {
    public final byte a;
    public final PasscodeActivity b;
    public final boolean c;

    public d78(PasscodeActivity passcodeActivity, boolean z, byte b) {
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
                    qc6 qc6Var = passcodeActivity.V;
                    if (qc6Var != null) {
                        bm.f3(qc6Var);
                        passcodeActivity.V = null;
                    }
                } else {
                    passcodeActivity.finishFragment();
                }
                uv7.e().k(53, new Object[0]);
                return;
            default:
                passcodeActivity.x.e(true, z);
                bm.r(passcodeActivity.U);
                return;
        }
    }
}
