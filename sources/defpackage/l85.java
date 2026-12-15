package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class l85 extends PasscodeActivity {
    public final boolean[] X;
    public final qmc Y;

    public l85(boolean[] zArr, qmc qmcVar) {
        super(3);
        this.X = zArr;
        this.Y = qmcVar;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.X[0]) {
            this.Y.a("PASSCODE_FAILED");
        }
    }
}
