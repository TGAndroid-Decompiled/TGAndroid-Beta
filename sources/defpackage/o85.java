package defpackage;

import org.telegram.ui.PasscodeActivity;
public final class o85 extends PasscodeActivity {
    public final boolean[] X;
    public final zmc Y;

    public o85(boolean[] zArr, zmc zmcVar) {
        super(3);
        this.X = zArr;
        this.Y = zmcVar;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (!this.X[0]) {
            this.Y.a("PASSCODE_FAILED");
        }
    }
}
