package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class j45 extends PasscodeActivity {
    public final boolean[] X;
    public final ngc Y;

    public j45(boolean[] zArr, ngc ngcVar) {
        super(3);
        this.X = zArr;
        this.Y = ngcVar;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.X[0]) {
            this.Y.a("PASSCODE_FAILED");
        }
    }
}
