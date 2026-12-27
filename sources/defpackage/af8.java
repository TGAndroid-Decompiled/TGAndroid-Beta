package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class af8 implements Runnable {
    public final byte a;
    public final PasscodeActivity b;

    public af8(PasscodeActivity passcodeActivity, byte b) {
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
                en4 en4Var = passcodeActivity.Z;
                if (en4Var != null) {
                    an.h3(en4Var);
                    passcodeActivity.Z = null;
                }
                passcodeActivity.finishFragment();
                return;
            case 2:
                passcodeActivity.presentFragment(new PasscodeActivity(0), true);
                xi6 xi6Var = passcodeActivity.Y;
                if (xi6Var != null) {
                    an.h3(xi6Var);
                    passcodeActivity.Y = null;
                    return;
                }
                return;
            case 3:
                af8 af8Var = new af8(passcodeActivity, (byte) 4);
                if (passcodeActivity.y0()) {
                    j = 150;
                } else {
                    j = 1000;
                }
                an.i3(af8Var, j);
                return;
            case 4:
                if (passcodeActivity.y0()) {
                    for (wo2 wo2Var : passcodeActivity.n.f) {
                        wo2Var.B(0.0f);
                    }
                    return;
                }
                passcodeActivity.f.a(0.0f);
                return;
            case 5:
                passcodeActivity.V = false;
                an.W3(passcodeActivity.r, false);
                return;
            default:
                passcodeActivity.F0();
                return;
        }
    }
}
