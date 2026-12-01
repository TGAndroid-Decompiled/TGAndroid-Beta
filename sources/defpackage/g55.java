package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class g55 extends PasscodeActivity {
    public final boolean[] X;
    public final phc Y;

    public g55(boolean[] zArr, phc phcVar) {
        super(3);
        this.X = zArr;
        this.Y = phcVar;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.X[0]) {
            this.Y.a("PASSCODE_FAILED");
        }
    }
}
