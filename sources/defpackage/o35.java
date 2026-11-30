package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class o35 extends PasscodeActivity {
    public final boolean[] X;
    public final gfc Y;

    public o35(boolean[] zArr, gfc gfcVar) {
        super(3);
        this.X = zArr;
        this.Y = gfcVar;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.X[0]) {
            this.Y.a("PASSCODE_FAILED");
        }
    }
}
